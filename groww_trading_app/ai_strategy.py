import numpy as np
from growwapi import GrowwAPI
from datetime import datetime, timedelta
import sys
import os

# This is needed so that this module can be run standalone for testing
# and also be imported by scripts in the root directory.
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from groww_trading_app.data import get_historical_data, get_live_data

# For simplicity, we'll use a predefined list of NIFTY 50 stocks.
NIFTY_50_STOCKS = [
    'ADANIENT', 'ADANIPORTS', 'APOLLOHOSP', 'ASIANPAINT', 'AXISBANK',
    'BAJAJ-AUTO', 'BAJFINANCE', 'BAJAJFINSV', 'BPCL', 'BHARTIARTL',
    'BRITANNIA', 'CIPLA', 'COALINDIA', 'DIVISLAB', 'DRREDDY',
    'EICHERMOT', 'GRASIM', 'HCLTECH', 'HDFCBANK', 'HDFCLIFE',
    'HEROMOTOCO', 'HINDALCO', 'HINDUNILVR', 'ICICIBANK', 'ITC',
    'INDUSINDBK', 'INFY', 'JSWSTEEL', 'KOTAKBANK', 'LTIM', 'LT',
    'M&M', 'MARUTI', 'NTPC', 'NESTLEIND', 'ONGC', 'POWERGRID',
    'RELIANCE', 'SBILIFE', 'SBIN', 'SUNPHARMA', 'TCS', 'TATACONSUM',
    'TATAMOTORS', 'TATASTEEL', 'TECHM', 'TITAN', 'ULTRACEMCO', 'UPL', 'WIPRO'
]


def screen_stocks(client: GrowwAPI, stock_universe: list = NIFTY_50_STOCKS):
    """
    Scans a universe of stocks and filters for candidates suitable for intraday trading.

    Criteria:
    1. High Volume: Today's volume is at least 1.5x the 20-day average volume.

    Args:
        client: The authenticated GrowwAPI client.
        stock_universe: A list of stock symbols to screen.

    Returns:
        A list of stock symbols that meet the screening criteria.
    """
    selected_stocks = []
    print("Starting stock screening...")

    end_date = datetime.now()
    start_date = end_date - timedelta(days=40) # Fetch 40 days to ensure we have at least 20 trading days.

    start_time_str = start_date.strftime("%Y-%m-%d %H:%M:%S")
    end_time_str = end_date.strftime("%Y-%m-%d %H:%M:%S")

    for i, symbol in enumerate(stock_universe):
        print(f"Screening {symbol} ({i+1}/{len(stock_universe)})...")
        try:
            # 1. Get live data for today's volume
            live_data = get_live_data(client, symbol)
            if not live_data or 'volume' not in live_data:
                print(f"  - Could not get live data for {symbol}. Skipping.")
                continue
            current_volume = live_data['volume']

            # 2. Get historical data for average volume
            historical_data = get_historical_data(client, symbol, start_time_str, end_time_str, interval=1440) # 1 day interval
            if not historical_data or 'candles' not in historical_data or len(historical_data['candles']) < 21: # Need 21 to get 20 previous days
                print(f"  - Not enough historical data for {symbol}. Skipping.")
                continue

            # The last candle is today's data, so we exclude it for the average calculation.
            volumes = [candle[5] for candle in historical_data['candles'][:-1]]

            # Ensure we have at least 20 days of historical volume
            if len(volumes) < 20:
                 print(f"  - Not enough historical data for {symbol} to calculate 20-day avg. Skipping.")
                 continue

            avg_20day_volume = np.mean(volumes[-20:])

            # 3. Apply the screening criteria
            if current_volume > 1.5 * avg_20day_volume and avg_20day_volume > 0:
                print(f"  -> {symbol} selected! (Current Vol: {current_volume}, Avg Vol: {avg_20day_volume:.0f})")
                selected_stocks.append(symbol)

        except Exception as e:
            print(f"  - An error occurred while screening {symbol}: {e}")
            continue

    print(f"\nScreening complete. Selected stocks: {selected_stocks}")
    return selected_stocks


import pandas as pd

def calculate_vwap(df: pd.DataFrame) -> float:
    """Calculates VWAP from a pandas DataFrame with intraday candle data."""
    # Ensure columns are numeric
    df['high'] = pd.to_numeric(df['high'])
    df['low'] = pd.to_numeric(df['low'])
    df['close'] = pd.to_numeric(df['close'])
    df['volume'] = pd.to_numeric(df['volume'])

    df['TP'] = (df['high'] + df['low'] + df['close']) / 3
    df['PV'] = df['TP'] * df['volume']

    if df['volume'].sum() == 0:
        return 0 # Avoid division by zero

    vwap = df['PV'].sum() / df['volume'].sum()
    return vwap

def run_vwap_strategy(client: GrowwAPI, symbol: str, position: dict):
    """
    Runs the VWAP crossover strategy for a single stock.

    Args:
        client: The authenticated GrowwAPI client.
        symbol: The stock symbol to trade.
        position: A dictionary tracking the current state (e.g., {'has_position': False, 'last_ltp': 0}).

    Returns:
        A string indicating the action to take: 'BUY', 'SELL', or 'HOLD'.
    """
    action = 'HOLD'
    try:
        # 1. Fetch intraday data for the current day
        end_time = datetime.now()
        start_time = end_time.replace(hour=9, minute=15, second=0, microsecond=0)

        start_time_str = start_time.strftime("%Y-%m-%d %H:%M:%S")
        end_time_str = end_time.strftime("%Y-%m-%d %H:%M:%S")

        historical_data = get_historical_data(client, symbol, start_time_str, end_time_str, interval=5)
        if not historical_data or 'candles' not in historical_data or not historical_data['candles']:
            print(f"  - ({symbol}) No intraday data available yet. Holding.")
            return 'HOLD'

        # Create a pandas DataFrame
        df = pd.DataFrame(historical_data['candles'], columns=['timestamp', 'open', 'high', 'low', 'close', 'volume'])

        # 2. Calculate VWAP
        vwap = calculate_vwap(df)
        if vwap == 0:
            print(f"  - ({symbol}) VWAP is zero, avoiding trade. Holding.")
            return 'HOLD'

        # 3. Get the Last Traded Price (LTP)
        live_data = get_live_data(client, symbol)
        if not live_data or 'last_price' not in live_data:
            print(f"  - ({symbol}) Could not get LTP. Holding.")
            return 'HOLD'
        ltp = live_data['last_price']

        print(f"  - ({symbol}) Current State | LTP: {ltp:.2f}, VWAP: {vwap:.2f}, Position: {'Yes' if position['has_position'] else 'No'}")

        # 4. Strategy Logic
        last_ltp = position.get('last_ltp', 0)

        # Buy signal: Price crosses above VWAP and we don't have a position
        if ltp > vwap and (last_ltp <= vwap or last_ltp == 0) and not position['has_position']:
            print(f"  -> ({symbol}) BUY SIGNAL DETECTED!")
            action = 'BUY'

        # Sell signal: Price crosses below VWAP and we have a position
        elif ltp < vwap and (last_ltp >= vwap or last_ltp == 0) and position['has_position']:
            print(f"  -> ({symbol}) SELL SIGNAL DETECTED!")
            action = 'SELL'

        # Update the last LTP for the next iteration
        position['last_ltp'] = ltp

    except Exception as e:
        print(f"  - ({symbol}) An error occurred during VWAP strategy execution: {e}")
        action = 'HOLD'

    return action
