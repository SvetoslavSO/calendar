package com.svet.calendar.calculator;

import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.rules.CalendarRules;
import org.springframework.stereotype.Component;

@Component
public class GregorianCalendarTypeCalculator implements CalendarTypeCalculator {


    private static final int ANCHOR_YEAR = 1601;
    private static final DayOfWeek ANCHOR_WEEKDAY = DayOfWeek.MONDAY;

    private final CalendarRules rules;

    public GregorianCalendarTypeCalculator(CalendarRules rules) {
        this.rules = rules;
    }

    @Override
    public CalendarKey calculate(int year) {
        int yearsPassed = year - ANCHOR_YEAR;
        long leapYears = countLeapYearsBefore(year) - countLeapYearsBefore(ANCHOR_YEAR);
        int weekLength = rules.daysInWeek();
        int dayOffset = (int) ((yearsPassed + leapYears) % weekLength);
        if (dayOffset < 0) {
            dayOffset += weekLength;
        }

        int firstDayIndex = (rules.indexInWeek(ANCHOR_WEEKDAY) + dayOffset) % weekLength;
        DayOfWeek firstDay = rules.weekdays().get(firstDayIndex);

        return CalendarKey.of(firstDay, rules.isLeapYear(year));
    }

    private long countLeapYearsBefore(int year) {
        long yearBefore = year - 1L;
        return yearBefore / 4 - yearBefore / 100 + yearBefore / 400;
    }
}
