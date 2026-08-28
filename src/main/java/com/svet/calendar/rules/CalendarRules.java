package com.svet.calendar.rules;

import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.Month;

import java.util.List;

public interface CalendarRules {
    int minYear();

    List<DayOfWeek> weekdays();

    default int daysInWeek() {
        return weekdays().size();
    }

    List<Month> months();

    default int monthsInYear() {
        return months().size();
    }

    int daysInMonth(Month month, boolean leapYear);

    boolean isLeapYear(int year);

    int indexInWeek(DayOfWeek dayOfWeek);
}
