package com.svet.calendar.controller;

import com.svet.calendar.dto.CalendarMapper;
import com.svet.calendar.service.CalendarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Year;

@Controller
public class CalendarPageController {

    private final CalendarService calendarService;
    private final CalendarMapper calendarMapper;

    public CalendarPageController(CalendarService calendarService, CalendarMapper calendarMapper) {
        this.calendarService = calendarService;
        this.calendarMapper = calendarMapper;
    }

    @GetMapping("/")
    public String calendar(@RequestParam(required = false) Integer year, Model model) {
        int targetYear = year != null ? year : Year.now().getValue();
        model.addAttribute("calendar", calendarMapper.toResponse(calendarService.getCalendar(targetYear)));
        model.addAttribute("currentYear", Year.now().getValue());
        return "calendar";
    }
}
