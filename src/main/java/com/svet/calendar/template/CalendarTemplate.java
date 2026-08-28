package com.svet.calendar.template;

import com.svet.calendar.model.CalendarKey;

import java.util.List;
import java.util.Objects;

public record CalendarTemplate(CalendarKey key, List<CalendarMonthTemplate> months) {

    public CalendarTemplate {
        Objects.requireNonNull(key, "key");
        months = List.copyOf(months);
    }
}
