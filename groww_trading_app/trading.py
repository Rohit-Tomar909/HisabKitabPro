from growwapi import GrowwAPI

def place_order(client: GrowwAPI, symbol: str, quantity: int, transaction_type: str, order_type: str = 'MARKET', price: float = 0):
    """
    Places a new order.

    Args:
        client: The authenticated GrowwAPI client.
        symbol: The trading symbol of the stock.
        quantity: The number of shares to trade.
        transaction_type: 'BUY' or 'SELL'.
        order_type: 'MARKET' or 'LIMIT'. Defaults to 'MARKET'.
        price: The price per share. Required for LIMIT orders.
    """
    try:
        order_params = {
            'trading_symbol': symbol,
            'quantity': quantity,
            'validity': client.VALIDITY_DAY,
            'exchange': client.EXCHANGE_NSE,
            'segment': client.SEGMENT_CASH,
            'product': client.PRODUCT_INTRADAY, # Using INTRADAY product type for the bot
            'order_type': getattr(client, f"ORDER_TYPE_{order_type.upper()}"),
            'transaction_type': getattr(client, f"TRANSACTION_TYPE_{transaction_type.upper()}")
        }
        if order_type.upper() == 'LIMIT':
            order_params['price'] = price

        order_response = client.place_order(**order_params)
        return order_response
    except Exception:
        # In a real app, you might want to log this exception
        return None

def modify_order(client: GrowwAPI, order_id: str, quantity: int, price: float):
    """
    Modifies an existing order.

    Args:
        client: The authenticated GrowwAPI client.
        order_id: The ID of the order to modify.
        quantity: The new quantity.
        price: The new price.
    """
    try:
        modify_response = client.modify_order(
            order_id=order_id,
            quantity=quantity,
            price=price
        )
        return modify_response
    except Exception:
        # In a real app, you might want to log this exception
        return None

def cancel_order(client: GrowwAPI, order_id: str):
    """
    Cancels an existing order.

    Args:
        client: The authenticated GrowwAPI client.
        order_id: The ID of the order to cancel.
    """
    try:
        cancel_response = client.cancel_order(order_id=order_id)
        return cancel_response
    except Exception:
        # In a real app, you might want to log this exception
        return None
