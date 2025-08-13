import subprocess
import os
import signal

PID_FILE = 'bot.pid'
LOG_FILE = 'bot_activity.log'

def start_bot(api_key: str, api_secret: str):
    """
    Starts the AI bot as a background process.

    Args:
        api_key: The user's Groww API key.
        api_secret: The user's Groww API secret.

    Returns:
        True if the bot was started successfully, False otherwise.
    """
    if get_bot_status():
        print("Bot is already running.")
        return False

    command = [
        'python',
        '../run_ai_bot.py',
        '--key', api_key,
        '--secret', api_secret
    ]

    # We run the bot from the web_app directory, so we need to specify the cwd
    process = subprocess.Popen(command, cwd='..')

    with open(PID_FILE, 'w') as f:
        f.write(str(process.pid))

    print(f"Bot started with PID: {process.pid}")
    return True

def stop_bot():
    """
    Stops the running AI bot process.

    Returns:
        True if the bot was stopped successfully, False otherwise.
    """
    if not get_bot_status():
        print("Bot is not running.")
        return False

    with open(PID_FILE, 'r') as f:
        pid = int(f.read())

    try:
        os.kill(pid, signal.SIGTERM)
        print(f"Sent SIGTERM to process {pid}")
        os.remove(PID_FILE)
        return True
    except ProcessLookupError:
        print(f"Process with PID {pid} not found. Removing stale PID file.")
        os.remove(PID_FILE)
        return False
    except Exception as e:
        print(f"An error occurred while trying to stop the bot: {e}")
        return False

def get_bot_status() -> bool:
    """
    Checks if the bot process is currently running.

    Returns:
        True if the bot is running, False otherwise.
    """
    if not os.path.exists(PID_FILE):
        return False

    with open(PID_FILE, 'r') as f:
        pid = int(f.read())

    # Check if a process with this PID exists
    try:
        os.kill(pid, 0)
    except OSError:
        # Process does not exist, remove stale PID file
        os.remove(PID_FILE)
        return False
    else:
        return True

def get_bot_logs(lines: int = 50) -> str:
    """
    Retrieves the last N lines from the bot's log file.

    Args:
        lines: The number of recent log lines to retrieve.

    Returns:
        A string containing the latest log entries.
    """
    if not os.path.exists(LOG_FILE):
        return "Log file not found. The bot may not have run yet."

    try:
        with open(LOG_FILE, 'r') as f:
            # Read all lines and return the last N
            log_lines = f.readlines()
            return "".join(log_lines[-lines:])
    except Exception as e:
        return f"Error reading log file: {e}"
