package de.ait.training.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {
    @GetMapping("/balance")
    public String balance(Authentication authentication) {
        String username = authentication.getName();
        return "Current balance for " + username + " is 1500 EUR";
    }

    @GetMapping("/transaction")
    public List<String> transaction(Authentication authentication) {
        return List.of("Payment -50 EUR to Amazone", "Salary +2000 EUR");
    }
}
