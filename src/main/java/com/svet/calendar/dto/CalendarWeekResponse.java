package com.svet.calendar.dto;

import java.util.List;

public record CalendarWeekResponse(
        int number,
        List<CalendarDayResponse> days
) {
}
