package com.svet.calendar.dto;

import com.svet.calendar.model.CalendarDay;
import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.CalendarMonth;
import com.svet.calendar.model.CalendarWeek;
import com.svet.calendar.model.CalendarYear;
import com.svet.calendar.model.WeekendProvider;
import com.svet.calendar.rules.CalendarRules;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CalendarMapper {

    private final WeekendProvider weekendProvider;
    private final CalendarRules rules;

    public CalendarMapper(WeekendProvider weekendProvider, CalendarRules rules) {
        this.weekendProvider = weekendProvider;
        this.rules = rules;
    }

    public CalendarResponse toResponse(CalendarYear calendar) {
        return new CalendarResponse(
                calendar.getYear(),
                toTypeResponse(calendar.getCalendarType()),
                toWeekdays(),
                calendar.getMonths().stream().map(this::toMonthResponse).toList()
        );
    }

    public CalendarTypeResponse toTypeResponse(CalendarKey key) {
        return new CalendarTypeResponse(
                key.getFirstDay(),
                key.isLeapYear(),
                key.describe()
        );
    }

    public DayLookupResponse toDayLookup(int year, int month, CalendarDay day) {
        return new DayLookupResponse(
                year,
                month,
                day.getNumber(),
                day.getDayOfWeek(),
                weekendProvider.isWeekend(day.getDayOfWeek())
        );
    }

    private List<WeekdayResponse> toWeekdays() {
        return rules.weekdays()
                .stream()
                .map(day -> new WeekdayResponse(day, day.getFullName(), day.getShortName()))
                .toList();
    }

    private CalendarMonthResponse toMonthResponse(CalendarMonth month) {
        return new CalendarMonthResponse(
                month.getMonth().getNumber(),
                month.getMonth().getFullName(),
                month.getWeeks().stream().map(this::toWeekResponse).toList()
        );
    }

    private CalendarWeekResponse toWeekResponse(CalendarWeek week) {
        return new CalendarWeekResponse(
                week.getNumber(),
                week.getDays().stream().map(this::toDayResponse).toList()
        );
    }

    private CalendarDayResponse toDayResponse(CalendarDay day) {
        if (day.isEmpty()) {
            return new CalendarDayResponse(null, null, false, true);
        }
        return new CalendarDayResponse(
                day.getNumber(),
                day.getDayOfWeek(),
                weekendProvider.isWeekend(day.getDayOfWeek()),
                false
        );
    }
}
