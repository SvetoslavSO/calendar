package com.svet.calendar.dto;

import com.svet.calendar.model.DayOfWeek;

public record CalendarDayResponse(
        Integer number,
        DayOfWeek dayOfWeek,
        boolean weekend,
        boolean empty
) {

    public boolean isWeekend() {
        return weekend;
    }

    public boolean isEmpty() {
        return empty;
    }
}
