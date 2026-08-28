package com.svet.calendar.model;

import java.util.Objects;

public final class CalendarDay {

    private static final CalendarDay EMPTY = new CalendarDay(null, null);

    private final Integer number;
    private final DayOfWeek dayOfWeek;

    private CalendarDay(Integer number, DayOfWeek dayOfWeek) {
        this.number = number;
        this.dayOfWeek = dayOfWeek;
    }

    public static CalendarDay of(int number, DayOfWeek dayOfWeek) {
        if (number < 1) {
            throw new IllegalArgumentException("Day number must be positive");
        }
        Objects.requireNonNull(dayOfWeek, "dayOfWeek");
        return new CalendarDay(number, dayOfWeek);
    }

    public static CalendarDay empty() {
        return EMPTY;
    }

    public boolean isEmpty() {
        return number == null;
    }

    public Integer getNumber() {
        return number;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }
}
