package com.svet.calendar.factory;

import com.svet.calendar.config.CalendarStructureProperties;
import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.Month;
import com.svet.calendar.rules.GregorianCalendarRules;
import com.svet.calendar.rules.GregorianLeapYearRule;
import com.svet.calendar.template.CalendarDayTemplate;
import com.svet.calendar.template.CalendarMonthTemplate;
import com.svet.calendar.template.CalendarTemplate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GregorianCalendarFactoryTest {

    private GregorianCalendarFactory factory;
    private GregorianCalendarRules rules;

    @BeforeEach
    void setUp() {
        rules = new GregorianCalendarRules(
                new CalendarStructureProperties(),
                new GregorianLeapYearRule()
        );
        factory = new GregorianCalendarFactory(rules);
    }

    @Test
    void createsFourteenTemplates() {
        assertThat(factory.templateCount()).isEqualTo(14);
    }

    @Test
    void leapFebruaryHasTwentyNineDays() {
        CalendarTemplate template = factory.get(CalendarKey.of(DayOfWeek.MONDAY, true));
        CalendarMonthTemplate february = template.months().get(1);

        assertThat(february.month()).isEqualTo(Month.FEBRUARY);
        long days = february.weeks().stream()
                .flatMap(week -> week.days().stream())
                .filter(day -> !day.isEmpty())
                .count();
        assertThat(days).isEqualTo(29);
    }

    @Test
    void commonFebruaryHasTwentyEightDays() {
        CalendarTemplate template = factory.get(CalendarKey.of(DayOfWeek.MONDAY, false));
        long days = template.months().get(1).weeks().stream()
                .flatMap(week -> week.days().stream())
                .filter(day -> !day.isEmpty())
                .count();
        assertThat(days).isEqualTo(28);
    }

    @Test
    void eachWeekHasConfiguredLength() {
        CalendarTemplate template = factory.get(CalendarKey.of(DayOfWeek.SUNDAY, false));
        for (CalendarMonthTemplate month : template.months()) {
            month.weeks().forEach(week ->
                    assertThat(week.days()).hasSize(rules.daysInWeek())
            );
        }
    }

    @Test
    void januaryStartsOnTemplateKeyWeekday() {
        CalendarTemplate template = factory.get(CalendarKey.of(DayOfWeek.WEDNESDAY, false));
        CalendarDayTemplate firstDay = template.months().get(0).weeks().get(0).days().stream()
                .filter(day -> !day.isEmpty())
                .findFirst()
                .orElseThrow();

        assertThat(firstDay.number()).isEqualTo(1);
        assertThat(firstDay.dayOfWeek()).isEqualTo(DayOfWeek.WEDNESDAY);
    }
}
