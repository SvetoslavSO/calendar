package com.svet.calendar.factory;

import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.template.CalendarTemplate;

public interface CalendarFactory {

    CalendarTemplate get(CalendarKey key);
}