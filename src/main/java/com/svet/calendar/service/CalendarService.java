package com.svet.calendar.service;

import com.svet.calendar.calculator.CalendarTypeCalculator;
import com.svet.calendar.exception.InvalidDateException;
import com.svet.calendar.exception.InvalidYearException;
import com.svet.calendar.factory.CalendarFactory;
import com.svet.calendar.model.CalendarDay;
import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.CalendarMonth;
import com.svet.calendar.model.CalendarWeek;
import com.svet.calendar.model.CalendarYear;
import com.svet.calendar.model.WeekendProvider;
import com.svet.calendar.rules.CalendarRules;
import com.svet.calendar.template.CalendarDayTemplate;
import com.svet.calendar.template.CalendarMonthTemplate;
import com.svet.calendar.template.CalendarTemplate;
import com.svet.calendar.template.CalendarWeekTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalendarService {

    private final CalendarRules rules;
    private final CalendarTypeCalculator calculator;
    private final CalendarFactory factory;
    private final WeekendProvider weekendProvider;

    public CalendarService(
            CalendarRules rules,
            CalendarTypeCalculator calculator,
            CalendarFactory factory,
            WeekendProvider weekendProvider
    ) {
        this.rules = rules;
        this.calculator = calculator;
        this.factory = factory;
        this.weekendProvider = weekendProvider;
    }

    public CalendarYear getCalendar(int year) {
        validateYear(year);
        CalendarKey key = calculator.calculate(year);
        return toYear(year, factory.get(key));
    }

    public CalendarKey getCalendarType(int year) {
        validateYear(year);
        return calculator.calculate(year);
    }

    public CalendarDay getDay(int year, int month, int day) {
        CalendarYear calendar = getCalendar(year);
        return calendar.findDay(month, day)
                .orElseThrow(() -> new InvalidDateException(
                        "Date does not exist: " + year + "-" + month + "-" + day
                ));
    }

    public boolean isWeekend(int year, int month, int day) {
        return weekendProvider.isWeekend(getDay(year, month, day).getDayOfWeek());
    }

    private CalendarYear toYear(int year, CalendarTemplate template) {
        List<CalendarMonth> months = template.months()
                .stream()
                .map(this::toMonth)
                .toList();
        return new CalendarYear(year, template.key(), months);
    }

    private CalendarMonth toMonth(CalendarMonthTemplate template) {
        List<CalendarWeek> weeks = template.weeks()
                .stream()
                .map(this::toWeek)
                .toList();
        return new CalendarMonth(template.month(), weeks);
    }

    private CalendarWeek toWeek(CalendarWeekTemplate template) {
        List<CalendarDay> days = template.days()
                .stream()
                .map(this::toDay)
                .toList();
        return new CalendarWeek(template.number(), days);
    }

    private CalendarDay toDay(CalendarDayTemplate template) {
        if (template.isEmpty()) {
            return CalendarDay.empty();
        }
        return CalendarDay.of(template.number(), template.dayOfWeek());
    }

    private void validateYear(int year) {
        if (year < rules.minYear()) {
            throw new InvalidYearException(
                    "Год должен быть не меньше " + rules.minYear()
            );
        }
    }
}
