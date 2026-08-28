package com.svet.calendar.dto;

import java.util.List;

public record CalendarResponse(
        int year,
        CalendarTypeResponse calendarType,
        List<WeekdayResponse> weekdays,
        List<CalendarMonthResponse> months
) {

    public String getCalendarDescription() {
        return calendarType.description();
    }
}
