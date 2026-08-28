package com.svet.calendar.template;

import com.svet.calendar.model.DayOfWeek;

public record CalendarDayTemplate(Integer number, DayOfWeek dayOfWeek) {

    private static final CalendarDayTemplate EMPTY = new CalendarDayTemplate(null, null);

    public static CalendarDayTemplate of(int number, DayOfWeek dayOfWeek) {
        return new CalendarDayTemplate(number, dayOfWeek);
    }

    public static CalendarDayTemplate empty() {
        return EMPTY;
    }

    public boolean isEmpty() {
        return number == null;
    }
}
