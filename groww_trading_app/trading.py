from growwapi import GrowwAPI

def place_order(client: GrowwAPI, symbol: str, quantity: int, price: float, transaction_type: str):
    """
    Places a new order.

    Args:
        client: The authenticated GrowwAPI client.
        symbol: The trading symbol of the stock.
        quantity: The number of shares to trade.
        price: The price per share.
        transaction_type: 'BUY' or 'SELL'.
    """
    try:
        # Note: The Groww API might have different names for these parameters.
        # This is based on the example in their documentation.
        # We might need to adjust this based on the actual API.
        order_response = client.place_order(
            trading_symbol=symbol,
            quantity=quantity,
            validity=client.VALIDITY_DAY,
            exchange=client.EXCHANGE_NSE,
            segment=client.SEGMENT_CASH,
            product=client.PRODUCT_CNC,
            order_type=client.ORDER_TYPE_LIMIT,
            transaction_type=transaction_type,
            price=price
        )
        print("Order placed successfully:", order_response)
        return order_response
    except Exception as e:
        print(f"An error occurred while placing the order: {e}")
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
        print("Order modified successfully:", modify_response)
        return modify_response
    except Exception as e:
        print(f"An error occurred while modifying the order: {e}")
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
        print("Order cancelled successfully:", cancel_response)
        return cancel_response
    except Exception as e:
        print(f"An error occurred while cancelling the order: {e}")
        return None
