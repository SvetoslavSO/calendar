package com.svet.calendar.template;

import com.svet.calendar.model.Month;

import java.util.List;

public record CalendarMonthTemplate(Month month, List<CalendarWeekTemplate> weeks) {

    public CalendarMonthTemplate {
        weeks = List.copyOf(weeks);
    }
}
