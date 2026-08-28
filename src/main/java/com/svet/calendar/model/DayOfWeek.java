package com.svet.calendar.model;

public enum DayOfWeek {

    MONDAY("Понедельник", "Пн"),
    TUESDAY("Вторник", "Вт"),
    WEDNESDAY("Среда", "Ср"),
    THURSDAY("Четверг", "Чт"),
    FRIDAY("Пятница", "Пт"),
    SATURDAY("Суббота", "Сб"),
    SUNDAY("Воскресенье", "Вс");

    private final String fullName;
    private final String shortName;

    DayOfWeek(String fullName, String shortName) {
        this.fullName = fullName;
        this.shortName = shortName;
    }

    public String getFullName() {
        return fullName;
    }

    public String getShortName() {
        return shortName;
    }

    public static DayOfWeek fromJavaTime(java.time.DayOfWeek dayOfWeek) {
        return valueOf(dayOfWeek.name());
    }

    public java.time.DayOfWeek toJavaTime() {
        return java.time.DayOfWeek.valueOf(name());
    }
}
