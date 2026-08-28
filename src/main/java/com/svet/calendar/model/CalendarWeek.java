package com.svet.calendar.model;

import java.util.List;
import java.util.Objects;

public final class CalendarWeek {

    private final int number;
    private final List<CalendarDay> days;

    public CalendarWeek(int number, List<CalendarDay> days) {
        if (number < 1) {
            throw new IllegalArgumentException("Week number must be positive");
        }
        this.number = number;
        this.days = List.copyOf(Objects.requireNonNull(days, "days"));
    }

    public int getNumber() {
        return number;
    }

    public List<CalendarDay> getDays() {
        return days;
    }

    public int length() {
        return days.size();
    }
}
