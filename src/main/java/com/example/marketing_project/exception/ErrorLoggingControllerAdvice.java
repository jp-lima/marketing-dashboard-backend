package com.example.marketing_project.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

@ControllerAdvice
public class ErrorLoggingControllerAdvice {

    @ExceptionHandler(Exception.class)
    public ModelAndView log(Exception ex, HttpServletRequest request) {
        System.out.println("[ERRO] " + request.getMethod() + " " + request.getRequestURI()
                + (request.getQueryString() != null ? "?" + request.getQueryString() : "")
                + " -> " + ex);
        ex.printStackTrace(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // Delega o tratamento ao Spring (preserva status HTTP e resposta padrão)
        return null;
    }
}