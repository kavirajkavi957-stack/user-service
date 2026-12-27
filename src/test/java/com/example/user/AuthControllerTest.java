package com.example.user;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AuthControllerTest {

    private int status(String name, String pass) {
        var config = new SecurityConfig();
        var encoder = config.passwordEncoder();
        var tokens = new TokenService("test-secret-that-is-at-least-32-characters", 3600);
        var controller = new AuthController(config.userDetailsService(encoder), encoder, tokens);
        return controller.login(new LoginRequest(name, pass)).getStatusCode().value();
    }

    @Test
    void login() {
        assertEquals(200, status("user", "user123"));
        assertEquals(401, status("user", "wrong"));
        assertEquals(401, status("nobody", "user123"));
        assertEquals(400, status(null, "user123"));
        assertEquals(400, status("user", null));
    }
}
