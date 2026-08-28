package com.svet.calendar.dto;

import java.util.List;

public record CalendarMonthResponse(
        int number,
        String name,
        List<CalendarWeekResponse> weeks
) {
}
