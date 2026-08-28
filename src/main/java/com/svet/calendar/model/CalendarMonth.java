package com.svet.calendar.model;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class CalendarMonth {

    private final Month month;
    private final List<CalendarWeek> weeks;

    public CalendarMonth(Month month, List<CalendarWeek> weeks) {
        this.month = Objects.requireNonNull(month, "month");
        this.weeks = List.copyOf(Objects.requireNonNull(weeks, "weeks"));
    }

    public Month getMonth() {
        return month;
    }

    public List<CalendarWeek> getWeeks() {
        return weeks;
    }

    public int weekCount() {
        return weeks.size();
    }

    public Optional<CalendarDay> findDay(int dayNumber) {
        return weeks.stream()
                .flatMap(week -> week.getDays().stream())
                .filter(day -> !day.isEmpty() && day.getNumber() == dayNumber)
                .findFirst();
    }
}
