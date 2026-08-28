package com.svet.calendar.rules;

import com.svet.calendar.config.CalendarStructureProperties;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.Month;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Component
public class GregorianCalendarRules implements CalendarRules {

    public static final int MIN_YEAR = 1601;

    private final CalendarStructureProperties structure;
    private final LeapYearRule leapYearRule;

    public GregorianCalendarRules(
            CalendarStructureProperties structure,
            LeapYearRule leapYearRule
    ) {
        this.structure = structure;
        this.leapYearRule = leapYearRule;
    }

    @Override
    public int minYear() {
        return MIN_YEAR;
    }

    @Override
    public List<DayOfWeek> weekdays() {
        return structure.getWeekdays();
    }

    @Override
    public List<Month> months() {
        return structure.getMonthLengths()
                .keySet()
                .stream()
                .sorted(Comparator.comparingInt(Month::getNumber))
                .toList();
    }

    @Override
    public int daysInMonth(Month month, boolean leapYear) {
        Map<Month, Integer> lengths = structure.getMonthLengths();
        Integer baseLength = lengths.get(month);
        if (baseLength == null) {
            throw new IllegalArgumentException("Unknown month in calendar structure: " + month);
        }
        if (leapYear && month == structure.getLeapMonth()) {
            return baseLength + structure.getLeapExtraDays();
        }
        return baseLength;
    }

    @Override
    public boolean isLeapYear(int year) {
        return leapYearRule.isLeapYear(year);
    }

    @Override
    public int indexInWeek(DayOfWeek dayOfWeek) {
        int index = weekdays().indexOf(dayOfWeek);
        if (index < 0) {
            throw new IllegalArgumentException("Weekday is not part of the configured week: " + dayOfWeek);
        }
        return index;
    }
}
