from growwapi import GrowwAPI

def get_live_data(client: GrowwAPI, symbol: str, exchange: str = 'NSE', segment: str = 'CASH'):
    """
    Fetches live market data for a given symbol.
    """
    try:
        quote = client.get_quote(
            trading_symbol=symbol,
            exchange=getattr(client, f"EXCHANGE_{exchange.upper()}"),
            segment=getattr(client, f"SEGMENT_{segment.upper()}")
        )
        print(f"Live data for {symbol}:")
        for key, value in quote.items():
            print(f"  {key}: {value}")
        return quote
    except Exception as e:
        print(f"An error occurred while fetching live data: {e}")
        return None

def get_historical_data(client: GrowwAPI, symbol: str, start_time: str, end_time: str, interval: int = 5, exchange: str = 'NSE', segment: str = 'CASH'):
    """
    Fetches historical candle data for a given symbol.
    """
    try:
        historical_data = client.get_historical_candle_data(
            trading_symbol=symbol,
            exchange=getattr(client, f"EXCHANGE_{exchange.upper()}"),
            segment=getattr(client, f"SEGMENT_{segment.upper()}"),
            start_time=start_time,
            end_time=end_time,
            interval_in_minutes=interval
        )
        print(f"Historical data for {symbol}:")
        for candle in historical_data.get('candles', []):
            # The timestamp is in epoch seconds, let's convert it to a readable format
            import datetime
            timestamp = datetime.datetime.fromtimestamp(candle[0])
            print(f"  Timestamp: {timestamp}, Open: {candle[1]}, High: {candle[2]}, Low: {candle[3]}, Close: {candle[4]}, Volume: {candle[5]}")
        return historical_data
    except Exception as e:
        print(f"An error occurred while fetching historical data: {e}")
        return None
