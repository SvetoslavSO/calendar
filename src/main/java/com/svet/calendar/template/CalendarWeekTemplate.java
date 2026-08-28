package com.svet.calendar.template;

import java.util.List;

public record CalendarWeekTemplate(int number, List<CalendarDayTemplate> days) {

    public CalendarWeekTemplate {
        days = List.copyOf(days);
    }
}
