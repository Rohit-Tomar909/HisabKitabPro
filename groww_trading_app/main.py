from auth import login

def main():
    """
    Main function to run the trading app.
    """
    print("Welcome to the AI-based Stock Trading App!")
    print("Please enter your Groww API credentials to continue.")

    # In a real application, you should use a more secure way to handle credentials,
    # such as environment variables or a configuration file.
    api_key = input("Enter your API Key: ")
    api_secret = input("Enter your API Secret: ")

    if not api_key or not api_secret:
        print("API Key and Secret cannot be empty.")
        return

    groww_client = login(api_key, api_secret)

    if groww_client:
        print("\nAuthentication successful!")
        from trading import place_order, modify_order, cancel_order
        from data import get_live_data, get_historical_data
        import datetime

        while True:
            print("\nPlease select an action:")
            print("1. Place an order")
            print("2. Modify an order")
            print("3. Cancel an order")
            print("4. Get live market data")
            print("5. Get historical data")
            print("6. Exit")

            choice = input("Enter your choice (1-6): ")

            if choice == '1':
                symbol = input("Enter stock symbol: ")
                quantity = int(input("Enter quantity: "))
                price = float(input("Enter price: "))
                transaction_type = input("Enter transaction type (BUY/SELL): ").upper()
                place_order(groww_client, symbol, quantity, price, transaction_type)
            elif choice == '2':
                order_id = input("Enter order ID to modify: ")
                quantity = int(input("Enter new quantity: "))
                price = float(input("Enter new price: "))
                modify_order(groww_client, order_id, quantity, price)
            elif choice == '3':
                order_id = input("Enter order ID to cancel: ")
                cancel_order(groww_client, order_id)
            elif choice == '4':
                symbol = input("Enter stock symbol: ")
                get_live_data(groww_client, symbol)
            elif choice == '5':
                symbol = input("Enter stock symbol: ")
                # Example: get data for the last 7 days
                end_time = datetime.datetime.now()
                start_time = end_time - datetime.timedelta(days=7)
                get_historical_data(groww_client, symbol, start_time.strftime("%Y-%m-%d %H:%M:%S"), end_time.strftime("%Y-%m-%d %H:%M:%S"))
            elif choice == '6':
                print("Exiting the application.")
                break
            else:
                print("Invalid choice. Please try again.")
    else:
        print("\nAuthentication failed. Please check your credentials.")

if __name__ == "__main__":
    main()
