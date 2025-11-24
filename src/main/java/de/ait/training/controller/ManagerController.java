package de.ait.training.controller;

import de.ait.training.service.ManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/manager")
@RequiredArgsConstructor
public class ManagerController {
    private final ManagerService managerService;

    @GetMapping("/hello")
    public String hello(Authentication authentication){
        return "Hello Manager " + authentication.getName() + "!";
    }

    @GetMapping("/report")
    public String report() {
        return "Management report: 42 processed today customer requests";
    }

    @GetMapping("/secret")
    public String secret() {
        return managerService.getSecretManagerData();
    }
}



