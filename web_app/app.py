import sys
import os
from flask import Flask, render_template, request, redirect, url_for, session, flash
import bot_manager
# Add the parent directory to the sys.path to allow imports from groww_trading_app
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
from groww_trading_app.auth import login as groww_login
from groww_trading_app.data import get_live_data
from growwapi import GrowwAPI

app = Flask(__name__)
app.secret_key = 'supersecretkey'  # Change this in a real application

@app.route('/')
def index():
    if 'access_token' in session:
        return redirect(url_for('dashboard'))
    return redirect(url_for('login'))

@app.route('/login', methods=['GET', 'POST'])
def login():
    error = None
    if request.method == 'POST':
        api_key = request.form['api_key']
        api_secret = request.form['api_secret']

        groww_client = groww_login(api_key, api_secret)

        if groww_client:
            session['access_token'] = groww_client.access_token
            return redirect(url_for('dashboard'))
        else:
            error = 'Invalid credentials. Please try again.'

    return render_template('login.html', error=error)

@app.route('/dashboard')
def dashboard():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    profile = None
    live_data = None
    live_data_error = None

    try:
        groww_client = GrowwAPI(access_token=session['access_token'])
        profile = groww_client.get_user_profile()

        symbol = request.args.get('symbol')
        if symbol:
            live_data = get_live_data(groww_client, symbol.upper())
            if not live_data:
                live_data_error = f"Could not fetch live data for symbol: {symbol}. Please check the symbol and try again."

    except Exception as e:
        # Handle expired token or other API errors
        return redirect(url_for('logout'))

    return render_template('dashboard.html', profile=profile, live_data=live_data, live_data_error=live_data_error)

@app.route('/trade', methods=['GET', 'POST'])
def trade():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    message = None
    if request.method == 'POST':
        try:
            groww_client = GrowwAPI(access_token=session['access_token'])

            from groww_trading_app.trading import place_order

            order_details = {
                'symbol': request.form['symbol'].upper(),
                'quantity': int(request.form['quantity']),
                'price': float(request.form['price']),
                'transaction_type': request.form['transaction_type']
            }

            response = place_order(groww_client, **order_details)

            if response:
                message = f"Order placed successfully! Order ID: {response.get('orderId', 'N/A')}"
            else:
                message = "Failed to place order. Please check the details and try again."
        except Exception as e:
            message = f"An error occurred: {e}"

    return render_template('trade.html', message=message)

@app.route('/history')
def history():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    chart_data = None
    error = None

    symbol = request.args.get('symbol')
    start_date = request.args.get('start_date')
    end_date = request.args.get('end_date')

    if symbol and start_date and end_date:
        try:
            groww_client = GrowwAPI(access_token=session['access_token'])
            from groww_trading_app.data import get_historical_data
            import datetime

            start_time = f"{start_date} 00:00:00"
            end_time = f"{end_date} 23:59:59"

            historical_data = get_historical_data(groww_client, symbol.upper(), start_time, end_time, interval=1440) # 1 day interval

            if historical_data and historical_data.get('candles'):
                candles = historical_data['candles']
                labels = [datetime.datetime.fromtimestamp(c[0]).strftime('%Y-%m-%d') for c in candles]
                values = [c[4] for c in candles] # Close price
                chart_data = {'labels': labels, 'values': values}
            else:
                error = f"Could not fetch historical data for {symbol}. Please check the symbol and date range."

        except Exception as e:
            error = f"An error occurred: {e}"

    return render_template('history.html', chart_data=chart_data, error=error)

@app.route('/logout')
def logout():
    session.pop('access_token', None)
    flash('You have been logged out.', 'success')
    return redirect(url_for('login'))

@app.route('/bot')
def bot_control():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    bot_running = bot_manager.get_bot_status()
    logs = bot_manager.get_bot_logs()

    return render_template('bot_control.html', bot_running=bot_running, logs=logs)

@app.route('/start-bot', methods=['POST'])
def start_bot():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    api_key = request.form['api_key']
    api_secret = request.form['api_secret']

    if bot_manager.start_bot(api_key, api_secret):
        flash('AI Bot started successfully!', 'success')
    else:
        flash('Failed to start AI Bot. Is it already running?', 'danger')

    return redirect(url_for('bot_control'))

@app.route('/stop-bot', methods=['POST'])
def stop_bot():
    if 'access_token' not in session:
        return redirect(url_for('login'))

    if bot_manager.stop_bot():
        flash('AI Bot stopped successfully!', 'success')
    else:
        flash('Failed to stop AI Bot. Was it running?', 'danger')

    return redirect(url_for('bot_control'))

if __name__ == '__main__':
    app.run(debug=True, host='0.0.0.0', port=8080)
