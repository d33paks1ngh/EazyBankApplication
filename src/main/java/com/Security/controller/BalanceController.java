package com.Security.controller;

import com.Security.model.AccountTransactions;
import com.Security.repository.AccountTransactionsRepository;
import com.Security.repository.AccountsRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class BalanceController {
    private final AccountTransactionsRepository accountTransactionsRepository;

    @GetMapping("/myBalance")
    public List<AccountTransactions> getBalance(@RequestParam long id){
        List<AccountTransactions> accountTransactions=accountTransactionsRepository.findByCustomerIdOrderByTransactionDtDesc(id);
        if(accountTransactions!=null){
            return accountTransactions;
        }
        else{
            return null;
        }
    }
}
