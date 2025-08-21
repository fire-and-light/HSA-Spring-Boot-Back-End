package com.example.demo.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Account;
import com.example.demo.services.CardService;

@RestController 
@CrossOrigin
public class CardController {
    private CardService cs;

    public CardController(CardService cs) {
        super();
        this.cs = cs;
    }

    @PostMapping("activate")
    public String issueCard(@RequestBody Account user) {
        return this.cs.issueCard(user.getEmail(), user.getName());
    }
}