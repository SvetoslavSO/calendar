package com.svet.calendar.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CalendarMonth {
    private int year;
    private int month;
    private String monthName;
    private List<List<CalendarDay>> weeks;

    public CalendarMonth(int year, int month) {
        if (year <= 1600) {
            throw new IllegalArgumentException("Year must be greater than 1600 (Gregorian calendar)");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }

        this.year = year;
        this.month = month;
        this.weeks = new ArrayList<>();
        this.monthName = getMonthName(month);

        buildWeeks();
    }

    private void buildWeeks() {
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDate current = firstDay;

        // Неделя начинается с понедельника
        List<CalendarDay> currentWeek = new ArrayList<>();

        // Заполнить пустые ячейки до дня, с которого начинается месяц
        DayOfWeek firstDayOfWeek = firstDay.getDayOfWeek();
        int dayOfWeekValue = firstDayOfWeek.getValue(); // Monday=1, Sunday=7

        for (int i = 1; i < dayOfWeekValue; i++) {
            currentWeek.add(new CalendarDay(0, "", false));
        }

        // Добавление дней
        int daysInMonth = current.lengthOfMonth();
        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = LocalDate.of(year, month, day);
            String dayName = date.getDayOfWeek().toString();

            currentWeek.add(new CalendarDay(day, dayName, true));

            // Если неделя закончена, добавить новую
            if (currentWeek.size() == 7) {
                weeks.add(new ArrayList<>(currentWeek));
                currentWeek.clear();
            }
        }

        // Заполнение пустых ячеек в последней неделе месяца
        while (!currentWeek.isEmpty() && currentWeek.size() < 7) {
            currentWeek.add(new CalendarDay(0, "", false));
        }

        if (!currentWeek.isEmpty()) {
            weeks.add(currentWeek);
        }
    }

    private String getMonthName(int month) {
        String[] monthNames = {
                "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
                "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
        };
        return monthNames[month - 1];
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public String getMonthName() {
        return monthName;
    }

    public List<List<CalendarDay>> getWeeks() {
        return weeks;
    }
}
