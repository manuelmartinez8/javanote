package com.app.javanotes.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Manejo genérico de cualquier excepción no controlada
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex, Model model) {

        logger.error("Error inesperado: {}", ex.getMessage(), ex);

        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorType", ex.getClass().getSimpleName());

        return "error-page"; // Debe existir una plantilla error-page.html
    }
}
