package com.svet.calendar.model;

public class CalendarDay {
    private int dayNumber;
    private String dayOfWeek;
    private boolean isValid;

    public CalendarDay(int dayNumber, String dayOfWeek, boolean isValid) {
        this.dayNumber = dayNumber;
        this.dayOfWeek = dayOfWeek;
        this.isValid = isValid;
    }

    public int getDayNumber() {
        return dayNumber;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public boolean isValid() {
        return isValid;
    }

    public boolean isWeekend() {
        if (!isValid) {
            return false;
        }
        return "SATURDAY".equals(dayOfWeek) || "SUNDAY".equals(dayOfWeek);
    }
}
