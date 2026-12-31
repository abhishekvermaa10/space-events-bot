# Space Events Bot

A Telegram bot that provides space information from NASA and other public space APIs.

## Features

- `/start` — Opens the inline menu.
- `/apod` — Shows today’s Astronomy Picture of the Day.
- `/apod DD.MM.YYYY` — Shows APOD for a specific date.
- `/launches` — Shows upcoming rocket launches.
- `/asteroids` — Shows up to five upcoming near-Earth asteroids, including size, miss distance, and hazard status.
- `/news` — Shows the latest space news.
- `/subscribe_apod` — Subscribes to daily APOD notifications.
- `/unsubscribe_apod` — Disables daily APOD notifications.
- `/help` — Shows available commands.

The main menu also provides inline buttons for APOD, launches, asteroids, and news.

## Requirements

- Java 25
- Maven, or the included Maven Wrapper
- A Telegram bot token
- A NASA API key for the asteroid feature

## Get the required credentials

### Telegram bot token

1. Open Telegram and search for [@BotFather](https://t.me/BotFather).
2. Send `/newbot`.
3. Follow the prompts to choose a display name and username.
4. Copy the token returned by BotFather.

### NASA API key

1. Open the [NASA API signup page](https://api.nasa.gov/).
2. Enter your name and email address.
3. Copy the API key sent to your email.

The NASA key is used for near-Earth asteroid data. APOD uses NASA’s public WordPress endpoint and does not require the NASA API key.

## Configuration

Set these environment variables before starting the application:

```env
TELEGRAM_BOT_TOKEN=your_telegram_bot_token
NASA_API_KEY=your_nasa_api_key
```

On PowerShell:

```powershell
$env:TELEGRAM_BOT_TOKEN = "your_telegram_bot_token"
$env:NASA_API_KEY = "your_nasa_api_key"
```

On Linux or macOS:

```bash
export TELEGRAM_BOT_TOKEN="your_telegram_bot_token"
export NASA_API_KEY="your_nasa_api_key"
```

## Run locally

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

After startup, open Telegram and send `/start` to your bot.

## Notes

- Requests from the same chat have a 10-second cooldown.
- APOD responses are cached in memory by date.
- APOD subscribers are stored in the configured JSON file at `/opt/telegram-bot/data/subscribers.json` by default.
- The application uses Spring Boot, Spring Cache, Telegram Bots, Jsoup, and Maven.
