package com.svet.calendar.factory;

import com.svet.calendar.exception.CalendarNotFoundException;
import com.svet.calendar.model.CalendarKey;
import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.Month;
import com.svet.calendar.rules.CalendarRules;
import com.svet.calendar.template.CalendarDayTemplate;
import com.svet.calendar.template.CalendarMonthTemplate;
import com.svet.calendar.template.CalendarTemplate;
import com.svet.calendar.template.CalendarWeekTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class GregorianCalendarFactory implements CalendarFactory {

    private final CalendarRules rules;
    private final Map<CalendarKey, CalendarTemplate> templates;

    public GregorianCalendarFactory(CalendarRules rules) {
        this.rules = rules;
        this.templates = createTemplates();
    }

    @Override
    public CalendarTemplate get(CalendarKey key) {
        CalendarTemplate template = templates.get(key);
        if (template == null) {
            throw new CalendarNotFoundException("Calendar template not found: " + key);
        }
        return template;
    }

    public int templateCount() {
        return templates.size();
    }

    private Map<CalendarKey, CalendarTemplate> createTemplates() {
        Map<CalendarKey, CalendarTemplate> result = new LinkedHashMap<>();

        for (boolean leapYear : new boolean[]{false, true}) {
            for (DayOfWeek firstDay : rules.weekdays()) {
                CalendarKey key = CalendarKey.of(firstDay, leapYear);
                result.put(key, createTemplate(key));
            }
        }

        return Collections.unmodifiableMap(result);
    }

    private CalendarTemplate createTemplate(CalendarKey key) {
        List<CalendarMonthTemplate> months = new ArrayList<>();
        int firstDayIndex = rules.indexInWeek(key.getFirstDay());

        for (Month month : rules.months()) {
            int daysInMonth = rules.daysInMonth(month, key.isLeapYear());
            months.add(createMonth(month, firstDayIndex, daysInMonth));
            firstDayIndex = (firstDayIndex + daysInMonth) % rules.daysInWeek();
        }

        return new CalendarTemplate(key, months);
    }

    private CalendarMonthTemplate createMonth(Month month, int firstDayIndex, int daysInMonth) {
        int weekLength = rules.daysInWeek();
        List<DayOfWeek> weekdays = rules.weekdays();
        List<CalendarWeekTemplate> weeks = new ArrayList<>();
        List<CalendarDayTemplate> currentWeek = new ArrayList<>(weekLength);

        for (int i = 0; i < firstDayIndex; i++) {
            currentWeek.add(CalendarDayTemplate.empty());
        }

        for (int day = 1; day <= daysInMonth; day++) {
            DayOfWeek dayOfWeek = weekdays.get((firstDayIndex + day - 1) % weekLength);
            currentWeek.add(CalendarDayTemplate.of(day, dayOfWeek));

            if (currentWeek.size() == weekLength) {
                weeks.add(new CalendarWeekTemplate(weeks.size() + 1, currentWeek));
                currentWeek = new ArrayList<>(weekLength);
            }
        }

        if (!currentWeek.isEmpty()) {
            while (currentWeek.size() < weekLength) {
                currentWeek.add(CalendarDayTemplate.empty());
            }
            weeks.add(new CalendarWeekTemplate(weeks.size() + 1, currentWeek));
        }

        return new CalendarMonthTemplate(month, weeks);
    }
}
