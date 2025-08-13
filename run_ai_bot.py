import time
import datetime
import logging
import argparse
from groww_trading_app.auth import login
from groww_trading_app.ai_strategy import screen_stocks, run_vwap_strategy
from groww_trading_app.trading import place_order

def setup_logging():
    """Sets up logging to a file and to the console."""
    logging.basicConfig(level=logging.INFO,
                        format='%(asctime)s - %(levelname)s - %(message)s',
                        filename='bot_activity.log',
                        filemode='a')
    # Also log to console
    console = logging.StreamHandler()
    console.setLevel(logging.INFO)
    formatter = logging.Formatter('%(asctime)s - %(levelname)s - %(message)s')
    console.setFormatter(formatter)
    logging.getLogger('').addHandler(console)

def main(api_key, api_secret):
    """
    Main function to run the AI trading bot.
    """
    logging.info("--- AI Trading Bot Initializing ---")

    # 1. Login
    groww_client = login(api_key, api_secret)

    if not groww_client:
        logging.error("Login failed. Exiting bot.")
        return

    logging.info("Login successful.")

    # 2. Run Stock Screener
    trade_list = screen_stocks(groww_client)

    if not trade_list:
        logging.info("No stocks met the screening criteria for today. Exiting bot.")
        return

    logging.info(f"Stocks selected for trading today: {trade_list}")

    # 3. Initialize positions and state
    positions = {symbol: {'has_position': False, 'last_ltp': 0} for symbol in trade_list}

    # Define market hours
    now = datetime.datetime.now()
    market_open = now.replace(hour=9, minute=15, second=0, microsecond=0)
    market_close = now.replace(hour=15, minute=15, second=0, microsecond=0)

    logging.info(f"--- Starting Trading Loop (will run from {market_open.strftime('%H:%M')} to {market_close.strftime('%H:%M')}) ---")

    # 4. Main Trading Loop
    while True:
        current_time = datetime.datetime.now()

        if current_time > market_close:
            logging.info("Market is closed. Proceeding to square off positions.")
            break

        if current_time < market_open:
            logging.info(f"Market not open yet. Waiting... (Current time: {current_time.strftime('%H:%M:%S')})")
            time.sleep(60)
            continue

        logging.info(f"--- New Iteration at {current_time.strftime('%Y-%m-%d %H:%M:%S')} ---")
        for symbol in trade_list:
            logging.info(f"Processing {symbol}...")

            action = run_vwap_strategy(groww_client, symbol, positions[symbol])

            if action == 'BUY':
                logging.info(f"Executing BUY for {symbol}")
                response = place_order(groww_client, symbol, quantity=1, transaction_type='BUY', order_type='MARKET')
                if response:
                    logging.info(f"BUY order placed successfully for {symbol}.")
                    positions[symbol]['has_position'] = True
                else:
                    logging.error(f"Failed to place BUY order for {symbol}.")

            elif action == 'SELL':
                logging.info(f"Executing SELL for {symbol}")
                response = place_order(groww_client, symbol, quantity=1, transaction_type='SELL', order_type='MARKET')
                if response:
                    logging.info(f"SELL order placed successfully for {symbol}.")
                    positions[symbol]['has_position'] = False
                else:
                    logging.error(f"Failed to place SELL order for {symbol}.")
            else: # HOLD
                logging.info(f"Holding {symbol}.")

        logging.info("Iteration complete. Waiting for 5 minutes...")
        time.sleep(300)

    logging.info("--- Market Closed ---")

    # 5. End-of-Day: Square off all open positions
    logging.info("Squaring off all open positions...")
    for symbol, state in positions.items():
        if state['has_position']:
            logging.info(f"Closing position for {symbol}...")
            response = place_order(groww_client, symbol, quantity=1, transaction_type='SELL', order_type='MARKET')
            if response:
                logging.info(f"SELL order placed to square off {symbol}.")
            else:
                logging.error(f"Failed to place SELL order to square off {symbol}.")

    logging.info("--- Bot session finished ---")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description="AI Trading Bot")
    parser.add_argument("--key", required=True, help="Groww API Key")
    parser.add_argument("--secret", required=True, help="Groww API Secret")
    args = parser.parse_args()

    setup_logging()
    main(args.key, args.secret)
