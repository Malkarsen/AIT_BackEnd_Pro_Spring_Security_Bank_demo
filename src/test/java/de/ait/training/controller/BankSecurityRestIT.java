package de.ait.training.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BankSecurityRestIT {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    private TestRestTemplate withAuth(String username, String password) {
        return restTemplate.withBasicAuth(username, password);
    }

    @Test
    @DisplayName("Public API is available without authorisation")
    void testPublicApiAccessWithoutAuth() {
        ResponseEntity<String> response =
                restTemplate.getForEntity(url("/api/public/info"), String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Bank API").contains("This is the public info endpoint");
    }

    @Test
    @DisplayName("Access without login to closed API")
    void testGetAccountBalanceWithoutAuth() {
        ResponseEntity<String> response =
                restTemplate.getForEntity(url("/api/account/balance"), String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }
}
