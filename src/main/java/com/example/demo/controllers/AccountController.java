package com.example.demo.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.models.Account;
import com.example.demo.services.AccountService;

@RestController 
@CrossOrigin
public class AccountController {
    private AccountService as;

    public AccountController(AccountService as) {
        super();
        this.as = as;
    }

    @PostMapping("signup")
    public String signUp(@RequestBody Account user) {
        return this.as.signUp(user.getEmail(), user.getName(), user.getPassword());
    }

    @PostMapping("login")
    public String signIn(@RequestBody Account user) {
        return this.as.signIn(user.getEmail(), user.getPassword());
    }
}