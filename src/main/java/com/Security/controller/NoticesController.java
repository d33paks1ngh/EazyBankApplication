package com.Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoticesController {
    @GetMapping("/notice")
    public String getNoticesDetails(){

        return "Notice details are returned from the db";
    }
}
