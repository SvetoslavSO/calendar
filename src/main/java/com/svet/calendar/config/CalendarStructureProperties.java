package com.svet.calendar.config;

import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.Month;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "calendar.structure")
public class CalendarStructureProperties {

    // неделя в порядке очереди
    private List<DayOfWeek> weekdays = new ArrayList<>(List.of(DayOfWeek.values()));

    // длина месяцев
    private Map<Month, Integer> monthLengths = defaultMonthLengths();

    // месяц, в котором будет содержаться дополнительный день в високосный год
    private Month leapMonth = Month.FEBRUARY;

    // количество лишних дней в високосный год
    private int leapExtraDays = 1;

    public List<DayOfWeek> getWeekdays() {
        return List.copyOf(weekdays);
    }

    public void setWeekdays(List<DayOfWeek> weekdays) {
        if (weekdays == null || weekdays.isEmpty()) {
            throw new IllegalArgumentException("Week must contain at least one weekday");
        }
        this.weekdays = new ArrayList<>(weekdays);
    }

    public Map<Month, Integer> getMonthLengths() {
        return Map.copyOf(monthLengths);
    }

    public void setMonthLengths(Map<Month, Integer> monthLengths) {
        if (monthLengths == null || monthLengths.isEmpty()) {
            throw new IllegalArgumentException("Year must contain at least one month");
        }
        this.monthLengths = new EnumMap<>(monthLengths);
    }

    public Month getLeapMonth() {
        return leapMonth;
    }

    public void setLeapMonth(Month leapMonth) {
        this.leapMonth = leapMonth;
    }

    public int getLeapExtraDays() {
        return leapExtraDays;
    }

    public void setLeapExtraDays(int leapExtraDays) {
        if (leapExtraDays < 0) {
            throw new IllegalArgumentException("Leap extra days cannot be negative");
        }
        this.leapExtraDays = leapExtraDays;
    }

    private static Map<Month, Integer> defaultMonthLengths() {
        Map<Month, Integer> lengths = new EnumMap<>(Month.class);
        lengths.put(Month.JANUARY, 31);
        lengths.put(Month.FEBRUARY, 28);
        lengths.put(Month.MARCH, 31);
        lengths.put(Month.APRIL, 30);
        lengths.put(Month.MAY, 31);
        lengths.put(Month.JUNE, 30);
        lengths.put(Month.JULY, 31);
        lengths.put(Month.AUGUST, 31);
        lengths.put(Month.SEPTEMBER, 30);
        lengths.put(Month.OCTOBER, 31);
        lengths.put(Month.NOVEMBER, 30);
        lengths.put(Month.DECEMBER, 31);
        return lengths;
    }
}
