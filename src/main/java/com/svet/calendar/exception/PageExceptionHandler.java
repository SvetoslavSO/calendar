package com.svet.calendar.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.time.Year;

@ControllerAdvice(assignableTypes = com.svet.calendar.controller.CalendarPageController.class)
public class PageExceptionHandler {

    @ExceptionHandler(InvalidYearException.class)
    public ModelAndView handleInvalidYear(InvalidYearException exception) {
        ModelAndView view = new ModelAndView("calendar");
        view.addObject("error", exception.getMessage());
        view.addObject("currentYear", Year.now().getValue());
        return view;
    }
}
