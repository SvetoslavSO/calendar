package com.svet.calendar.rules;

import org.springframework.stereotype.Component;

@Component
public class GregorianLeapYearRule implements LeapYearRule {

    @Override
    public boolean isLeapYear(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }
}
