package com.svet.calendar.model;

import java.util.Objects;

public final class CalendarKey {

    private final DayOfWeek firstDay;
    private final boolean leapYear;

    private CalendarKey(DayOfWeek firstDay, boolean leapYear) {
        this.firstDay = Objects.requireNonNull(firstDay, "firstDay");
        this.leapYear = leapYear;
    }

    public static CalendarKey of(DayOfWeek firstDay, boolean leapYear) {
        return new CalendarKey(firstDay, leapYear);
    }

    public DayOfWeek getFirstDay() {
        return firstDay;
    }

    public boolean isLeapYear() {
        return leapYear;
    }

    public String describe() {
        String yearType = leapYear ? "високосный" : "невисокосный";
        return yearType + " год, начинается с " + firstDay.getFullName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CalendarKey other)) {
            return false;
        }
        return leapYear == other.leapYear && firstDay == other.firstDay;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstDay, leapYear);
    }

    @Override
    public String toString() {
        return firstDay.name() + (leapYear ? "_LEAP" : "_COMMON");
    }
}
