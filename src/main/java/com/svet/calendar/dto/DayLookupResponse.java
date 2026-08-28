package com.svet.calendar.dto;

import com.svet.calendar.model.DayOfWeek;

public record DayLookupResponse(
        int year,
        int month,
        int day,
        DayOfWeek dayOfWeek,
        boolean weekend
) {
}
