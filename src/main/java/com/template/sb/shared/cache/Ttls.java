package com.template.sb.shared.cache;

public enum Ttls {
    ONE_MINUTE(1 * 60),
    TWO_MINUTES(2 * 60),
    FIVE_MINUTES(5 * 60),
    TEN_MINUTES(10 * 60),
    THIRTY_MINUTES(30 * 60),
    ONE_HOUR(60 * 60),
    SIX_HOURS(6 * 60 * 60),
    TWELVE_HOURS(12 * 60 * 60),
    ONE_DAY(24 * 60 * 60),
    SEVEN_DAYS(7 * 24 * 60 * 60),
    ONE_MONTH(30 * 24 * 60 * 60),
    ONE_YEAR(365 * 24 * 60 * 60);

    private final int seconds;

    Ttls(int seconds) {
        this.seconds = seconds;
    }

    public int getSeconds() {
        return seconds;
    }
}
