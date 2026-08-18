package com.svet.calendar.controller;

import com.svet.calendar.model.CalendarYear;
import com.svet.calendar.service.CalendarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;
    @GetMapping("/")
    public String getCalendar(
            @RequestParam(value = "year", required = false) Integer year,
            Model model) {

        if (year == null) {
            year = java.time.Year.now().getValue();
        }

        // Validate year
        if (!calendarService.isValidYear(year)) {
            model.addAttribute("error", "Год должен быть больше 1600 (григорианский календарь)");
            model.addAttribute("currentYear", java.time.Year.now().getValue());
            return "calendar";
        }

        CalendarYear calendarYear = calendarService.generateCalendar(year);

        model.addAttribute("calendarYear", calendarYear);
        model.addAttribute("currentYear", java.time.Year.now().getValue());

        return "calendar";
    }
}
