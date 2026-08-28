package com.svet.calendar.controller;

import com.svet.calendar.dto.CalendarMapper;
import com.svet.calendar.dto.CalendarResponse;
import com.svet.calendar.dto.CalendarTypeResponse;
import com.svet.calendar.dto.DayLookupResponse;
import com.svet.calendar.service.CalendarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/calendars", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Calendar", description = "Gregorian calendar for years from 1601")
public class CalendarRestController {

    private final CalendarService calendarService;
    private final CalendarMapper calendarMapper;

    public CalendarRestController(CalendarService calendarService, CalendarMapper calendarMapper) {
        this.calendarService = calendarService;
        this.calendarMapper = calendarMapper;
    }

    @GetMapping("/{year}")
    @Operation(summary = "Get a full calendar for the given year")
    public CalendarResponse getCalendar(
            @Parameter(description = "Gregorian year, 1601 or later")
            @PathVariable int year
    ) {
        return calendarMapper.toResponse(calendarService.getCalendar(year));
    }

    @GetMapping("/{year}/type")
    @Operation(summary = "Determine the calendar type (first weekday and leap/common year)")
    public CalendarTypeResponse getCalendarType(@PathVariable int year) {
        return calendarMapper.toTypeResponse(calendarService.getCalendarType(year));
    }

    @GetMapping("/{year}/months/{month}/days/{day}")
    @Operation(summary = "Look up a single day and whether it is a weekend")
    public DayLookupResponse getDay(
            @PathVariable int year,
            @PathVariable int month,
            @PathVariable int day
    ) {
        return calendarMapper.toDayLookup(year, month, calendarService.getDay(year, month, day));
    }
}
