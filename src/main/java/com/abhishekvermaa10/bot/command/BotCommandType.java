package com.abhishekvermaa10.bot.command;

public enum BotCommandType {

    START("start"),
    APOD("apod"),
    LAUNCHES("launches"),
    ASTEROIDS("asteroids"),
    NEWS("news"),
    SUBSCRIBE_APOD("subscribe_apod"),
    UNSUBSCRIBE_APOD("unsubscribe_apod"),
    HELP("help");

    private final String value;

    BotCommandType(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

}
