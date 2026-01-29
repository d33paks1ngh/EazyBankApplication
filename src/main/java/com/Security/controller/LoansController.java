package com.Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoansController {
    @GetMapping("/myLoan")
    public String getLoanDetails(){
        return "here is the loan details";
    }
}
