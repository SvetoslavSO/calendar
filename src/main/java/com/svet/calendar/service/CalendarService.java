package com.svet.calendar.service;

import com.svet.calendar.model.CalendarYear;
import org.springframework.stereotype.Service;

@Service
public class CalendarService {

    public CalendarYear generateCalendar(int year) {
        return new CalendarYear(year);
    }

    public boolean isValidYear(int year) {
        return year > 1600;
    }
}
