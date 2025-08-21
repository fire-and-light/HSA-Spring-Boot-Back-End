package com.example.demo.services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.models.Account;
import com.example.demo.repositories.AccountRepository;

@Service
public class AccountService {
    private AccountRepository ar;
    private CardService cs;

    public AccountService(AccountRepository ar, CardService cs) {
        super();
        this.ar = ar;
        this.cs = cs;
    }

    @Transactional
    public String signUp(String email, String name, String password) {
        Optional<Account> optional = this.ar.findByEmail(email);

        if (!optional.isEmpty()) {
            return "An account with that email already exists";

        } else if (email.contains(" ")) {
            return "Email must not include spaces";

        } else if (email.equals("")) {
            return "Email must not be empty";

        } else {
            Account user = new Account(email, name, password);
            this.ar.save(user);
            this.cs.issueCard(email, name);
            return "Account created!";
        }
    }

    @Transactional
    public String signIn(String email, String password) {
        Optional<Account> optional = this.ar.findByEmail(email);

        if (optional.isEmpty()) {
            return "No account with that email exists";

        } else {
            Account user = optional.get();

            if (!password.equals(user.getPassword())) {
                return "Invalid password";
    
            } else {
                return "Signed in!";
            }
        }
    }
}