package com.labj86.springboot.interceptor_horario.interceptors;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CalendarInterceptor implements HandlerInterceptor{
    
    @Value("${config.calendar.open}")
    private int open;

    @Value("${config.calendar.close}")
    private Integer close;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        if (hour >= open && hour < close) {
            
            StringBuilder message = new StringBuilder("Bienvenido. Atendemos desde las ");
            message.append(open).append(" hrs hasta las ").append(close).append(" hrs. ");
            message.append("Current time: ").append(hour).append(" - Access granted");

            request.setAttribute("message", message.toString());

            return true;
        }

        
        Map<String, Object> data = new HashMap<>();
        String message = "Lo sentimos, el horario de atención es de " + open + " a " + close + " horas.";
        data.put("message", message);
        data.put("date", new Date().toString());
        
        ObjectMapper mapper = new ObjectMapper();
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.getWriter().write(mapper.writeValueAsString(data));
        
        return false;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) throws Exception {
        
    }

}
