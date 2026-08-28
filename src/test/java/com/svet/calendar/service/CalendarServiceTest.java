package com.svet.calendar.service;

import com.svet.calendar.calculator.GregorianCalendarTypeCalculator;
import com.svet.calendar.config.CalendarStructureProperties;
import com.svet.calendar.config.WeekendConfiguration;
import com.svet.calendar.exception.InvalidYearException;
import com.svet.calendar.factory.GregorianCalendarFactory;
import com.svet.calendar.model.CalendarYear;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.rules.GregorianCalendarRules;
import com.svet.calendar.rules.GregorianLeapYearRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalendarServiceTest {

    private CalendarService calendarService;

    @BeforeEach
    void setUp() {
        GregorianCalendarRules rules = new GregorianCalendarRules(
                new CalendarStructureProperties(),
                new GregorianLeapYearRule()
        );
        WeekendConfiguration weekendConfiguration = new WeekendConfiguration();
        weekendConfiguration.setDays(Set.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY));

        calendarService = new CalendarService(
                rules,
                new GregorianCalendarTypeCalculator(rules),
                new GregorianCalendarFactory(rules),
                weekendConfiguration
        );
    }

    @Test
    void buildsTwelveMonthsForGregorianYear() {
        CalendarYear calendar = calendarService.getCalendar(2024);
        assertThat(calendar.getYear()).isEqualTo(2024);
        assertThat(calendar.monthCount()).isEqualTo(12);
        assertThat(calendar.getCalendarType().isLeapYear()).isTrue();
    }

    @Test
    void saturdayIsWeekend() {
        assertThat(calendarService.isWeekend(2024, 1, 6)).isTrue();
        assertThat(calendarService.isWeekend(2024, 1, 1)).isFalse();
    }

    @Test
    void rejectsYearBeforeMinimum() {
        assertThatThrownBy(() -> calendarService.getCalendar(1600))
                .isInstanceOf(InvalidYearException.class);
    }
}
