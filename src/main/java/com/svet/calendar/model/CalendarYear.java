package com.svet.calendar.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class CalendarYear {
    private int year;
    private List<CalendarMonth> months;

    public CalendarYear(int year) {
        if (year <= 1600) {
            throw new IllegalArgumentException("Year must be greater than 1600 (Gregorian calendar)");
        }

        this.year = year;
        this.months = new ArrayList<>();

        // Создание 12 месяцев для года
        for (int month = 1; month <= 12; month++) {
            months.add(new CalendarMonth(year, month));
        }
    }

    public CalendarMonth getMonth(int monthNumber) {
        if (monthNumber < 1 || monthNumber > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
        return months.get(monthNumber - 1);
    }

    public List<CalendarMonth> getAllMonths() {
        return months;
    }

    public int getYear() {
        return year;
    }

    public String getCalendarDescription() {
        DayOfWeek firstDay = LocalDate.of(year, 1, 1).getDayOfWeek();
        String dayName = getRussianDayOfWeek(firstDay);
        return (Year.isLeap(year) ? "Високосный" : "Обычный") +
                " год, начинается с " + dayName;
    }

    private String getRussianDayOfWeek(DayOfWeek dayOfWeek) {
        return switch (dayOfWeek) {
            case MONDAY -> "понедельника";
            case TUESDAY -> "вторника";
            case WEDNESDAY -> "среды";
            case THURSDAY -> "четверга";
            case FRIDAY -> "пятницы";
            case SATURDAY -> "субботы";
            case SUNDAY -> "воскресенья";
        };
    }

    public String getDayOfWeek(int day, int month) {
        return LocalDate.of(year, month, day)
                .getDayOfWeek()
                .toString();
    }
}
