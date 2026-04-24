package com.coupangapi.sample.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class testController {

    @GetMapping("/test")
    public String getMethodName(@RequestParam(required = false) String param) {
        return "Hello, World!";
    }
}