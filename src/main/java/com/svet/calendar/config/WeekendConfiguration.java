package com.svet.calendar.config;

import com.svet.calendar.model.DayOfWeek;
import com.svet.calendar.model.WeekendProvider;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.EnumSet;
import java.util.Set;

@ConfigurationProperties(prefix = "calendar.weekend")
public class WeekendConfiguration implements WeekendProvider {

    private Set<DayOfWeek> days = EnumSet.of(
            DayOfWeek.SATURDAY,
            DayOfWeek.SUNDAY
    );

    public Set<DayOfWeek> getDays() {
        return EnumSet.copyOf(days);
    }

    public void setDays(Set<DayOfWeek> days) {
        if (days == null || days.isEmpty()) {
            this.days = EnumSet.noneOf(DayOfWeek.class);
            return;
        }
        this.days = EnumSet.copyOf(days);
    }

    @Override
    public boolean isWeekend(DayOfWeek dayOfWeek) {
        return dayOfWeek != null && days.contains(dayOfWeek);
    }
}
