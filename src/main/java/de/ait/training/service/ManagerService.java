package de.ait.training.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ManagerService {
    @PreAuthorize("hasRole('MANAGER')")
    public String getSecretManagerData() {
        return "Secret manager data only for manager";
    }
}
