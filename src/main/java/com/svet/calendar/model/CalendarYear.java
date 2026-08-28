package com.svet.calendar.model;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class CalendarYear {

    private final int year;
    private final CalendarKey calendarType;
    private final List<CalendarMonth> months;

    public CalendarYear(int year, CalendarKey calendarType, List<CalendarMonth> months) {
        this.year = year;
        this.calendarType = Objects.requireNonNull(calendarType, "calendarType");
        this.months = List.copyOf(Objects.requireNonNull(months, "months"));
    }

    public int getYear() {
        return year;
    }

    public CalendarKey getCalendarType() {
        return calendarType;
    }

    public List<CalendarMonth> getMonths() {
        return months;
    }

    public int monthCount() {
        return months.size();
    }

    public Optional<CalendarMonth> findMonth(int monthNumber) {
        return months.stream()
                .filter(month -> month.getMonth().getNumber() == monthNumber)
                .findFirst();
    }

    public Optional<CalendarDay> findDay(int monthNumber, int dayNumber) {
        return findMonth(monthNumber).flatMap(month -> month.findDay(dayNumber));
    }
}
