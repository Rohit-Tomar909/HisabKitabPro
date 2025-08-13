import pyotp
from growwapi import GrowwAPI

def login(api_key: str, api_secret: str) -> GrowwAPI:
    """
    Authenticates with the Groww API using TOTP and returns a client instance.

    Args:
        api_key: Your Groww API key.
        api_secret: Your Groww API secret for TOTP.

    Returns:
        An initialized GrowwAPI client or None if authentication fails.
    """
    try:
        totp_gen = pyotp.TOTP(api_secret)
        totp = totp_gen.now()
        access_token = GrowwAPI.get_access_token(api_key, totp)
        groww = GrowwAPI(access_token)
        print("Successfully logged in to Groww.")
        return groww
    except Exception as e:
        print(f"An error occurred during authentication: {e}")
        return None
