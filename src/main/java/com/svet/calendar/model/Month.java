package com.svet.calendar.model;

public enum Month {

    JANUARY(1, "Январь", "Янв"),
    FEBRUARY(2, "Февраль", "Фев"),
    MARCH(3, "Март", "Мар"),
    APRIL(4, "Апрель", "Апр"),
    MAY(5, "Май", "Май"),
    JUNE(6, "Июнь", "Июн"),
    JULY(7, "Июль", "Июл"),
    AUGUST(8, "Август", "Авг"),
    SEPTEMBER(9, "Сентябрь", "Сен"),
    OCTOBER(10, "Октябрь", "Окт"),
    NOVEMBER(11, "Ноябрь", "Ноя"),
    DECEMBER(12, "Декабрь", "Дек");

    private final int number;
    private final String fullName;
    private final String shortName;

    Month(
            int number,
            String fullName,
            String shortName
    ) {
        this.number = number;
        this.fullName = fullName;
        this.shortName = shortName;
    }

    public int getNumber() {
        return number;
    }

    public String getFullName() {
        return fullName;
    }

    public String getShortName() {
        return shortName;
    }

    public static Month fromNumber(int number) {

        if (number < 1 || number > 12) {
            throw new IllegalArgumentException(
                    "Month must be between 1 and 12"
            );
        }

        return values()[number - 1];
    }
}