package com.svet.calendar.calculator;

import com.svet.calendar.config.CalendarStructureProperties;
import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.rules.GregorianCalendarRules;
import com.svet.calendar.rules.GregorianLeapYearRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class GregorianCalendarTypeCalculatorTest {

    private GregorianCalendarTypeCalculator calculator;
    private GregorianCalendarRules rules;

    @BeforeEach
    void setUp() {
        rules = new GregorianCalendarRules(
                new CalendarStructureProperties(),
                new GregorianLeapYearRule()
        );
        calculator = new GregorianCalendarTypeCalculator(rules);
    }

    @ParameterizedTest
    @ValueSource(ints = {1601, 1900, 2000, 2023, 2024, 2025, 2100})
    void firstWeekdayMatchesJavaTime(int year) {
        CalendarKey key = calculator.calculate(year);
        java.time.DayOfWeek expected = LocalDate.of(year, 1, 1).getDayOfWeek();

        assertThat(key.getFirstDay()).isEqualTo(DayOfWeek.fromJavaTime(expected));
        assertThat(key.isLeapYear()).isEqualTo(rules.isLeapYear(year));
    }

    @Test
    void year2000IsLeapAndStartsOnSaturday() {
        CalendarKey key = calculator.calculate(2000);
        assertThat(key.isLeapYear()).isTrue();
        assertThat(key.getFirstDay()).isEqualTo(DayOfWeek.SATURDAY);
    }

    @Test
    void year1900IsCommonAndStartsOnMonday() {
        CalendarKey key = calculator.calculate(1900);
        assertThat(key.isLeapYear()).isFalse();
        assertThat(key.getFirstDay()).isEqualTo(DayOfWeek.MONDAY);
    }
}
