package com.abhishekvermaa10.bot.action;

public enum CallbackAction {

    APOD("apod"),
    LAUNCHES("launches"),
    ASTEROIDS("asteroids"),
    NEWS("news");

    private final String value;

    CallbackAction(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

}
