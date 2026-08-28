package com.svet.calendar.model;

@FunctionalInterface
public interface WeekendProvider {

    boolean isWeekend(DayOfWeek dayOfWeek);
}
