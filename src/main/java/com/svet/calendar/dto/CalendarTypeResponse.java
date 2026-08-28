package com.svet.calendar.dto;

import com.svet.calendar.model.DayOfWeek;

public record CalendarTypeResponse(
        DayOfWeek firstWeekday,
        boolean leapYear,
        String description
) {
}
