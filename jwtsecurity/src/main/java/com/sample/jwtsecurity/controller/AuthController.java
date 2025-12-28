package com.sample.jwtsecurity.controller;

import com.sample.jwtsecurity.dto.AuthResponse;
import com.sample.jwtsecurity.dto.LoginRequest;
import com.sample.jwtsecurity.dto.SignupRequest;
import com.sample.jwtsecurity.service.AuthService;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostConstruct
    public void init() {
        System.out.println("🔥🔥 AuthController LOADED 🔥🔥");
    }

    @GetMapping("/_health")
    public String health() {
        System.out.println("🔥 HEALTH ENDPOINT HIT");
        return "UP";
    }

    @PostMapping("/signup")
    public Map<String, String> signup(@RequestBody SignupRequest request) {
        System.out.println("👉 Signup API hit for email: " + request.getEmailId());
        Map<String, String> map = new HashMap<>();
        authService.register(request);
        map.put("Status", "Success");
        return map;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
