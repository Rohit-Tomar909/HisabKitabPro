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
        return quote
    except Exception:
        # In a real app, you might want to log this exception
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
        return historical_data
    except Exception:
        # In a real app, you might want to log this exception
        return None
