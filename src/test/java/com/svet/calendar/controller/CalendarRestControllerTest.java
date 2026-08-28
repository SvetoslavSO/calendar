package com.svet.calendar.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CalendarRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsCalendarFor2024() throws Exception {
        mockMvc.perform(get("/api/calendars/2024"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.year").value(2024))
                .andExpect(jsonPath("$.calendarType.leapYear").value(true))
                .andExpect(jsonPath("$.calendarType.firstWeekday").value("MONDAY"))
                .andExpect(jsonPath("$.months.length()").value(12));
    }

    @Test
    void rejectsYearBefore1601() throws Exception {
        mockMvc.perform(get("/api/calendars/1600"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void looksUpWeekendDay() throws Exception {
        mockMvc.perform(get("/api/calendars/2024/months/1/days/6"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dayOfWeek").value("SATURDAY"))
                .andExpect(jsonPath("$.weekend").value(true));
    }
}
