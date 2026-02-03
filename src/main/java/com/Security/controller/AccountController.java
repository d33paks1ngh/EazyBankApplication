package com.Security.controller;

import com.Security.model.Accounts;
import com.Security.repository.AccountsRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AccountController {

    private final AccountsRepository accountsRepository;
    @GetMapping("/myAccount")
    public Accounts getAccountDetails(@RequestParam long id){
        Accounts accounts= accountsRepository.findByCustomerId(id);
        if(accounts!=null) return accounts;
        else return null;
    }
}
