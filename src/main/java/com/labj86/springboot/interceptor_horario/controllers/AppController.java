package com.labj86.springboot.interceptor_horario.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api")
public class AppController {
    
    @GetMapping("foo")
    public ResponseEntity<?> foo(HttpServletRequest request) {

        Map<String, Object> data = new HashMap<>();
        data.put("title", "Bienvenido al sistema de atención");
        data.put("time", new Date());
        data.put("message", request.getAttribute("message"));

        return ResponseEntity.ok(data);
    }
    
}
