package com.svet.calendar.dto;

import com.svet.calendar.model.DayOfWeek;

public record WeekdayResponse(
        DayOfWeek name,
        String fullName,
        String shortName
) {
}
