package com.example.marketing_project.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestErrorLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        long start = System.currentTimeMillis();
        boolean logged = false;
        try {
            filterChain.doFilter(request, response);
        } catch (Exception ex) {
            logged = true;
            System.out.println("[ERRO] " + request.getMethod() + " " + buildUri(request)
                    + " -> exceção: " + ex);
            if (ex instanceof ServletException) {
                throw (ServletException) ex;
            }
            if (ex instanceof IOException) {
                throw (IOException) ex;
            }
            throw new ServletException(ex);
        } finally {
            int status = response.getStatus();
            if (!logged && status >= 400) {
                System.out.println("[ERRO] " + request.getMethod() + " " + buildUri(request)
                        + " -> HTTP " + status + " (" + (System.currentTimeMillis() - start) + "ms)");
            }
        }
    }

    private String buildUri(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        return query != null ? uri + "?" + query : uri;
    }
}