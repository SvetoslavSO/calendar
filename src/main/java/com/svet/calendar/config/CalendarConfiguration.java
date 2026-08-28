package com.svet.calendar.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        WeekendConfiguration.class,
        CalendarStructureProperties.class
})
public class CalendarConfiguration {
}
