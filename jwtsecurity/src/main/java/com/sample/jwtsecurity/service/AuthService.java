package com.sample.jwtsecurity.service;

import com.sample.jwtsecurity.dto.AuthResponse;
import com.sample.jwtsecurity.dto.LoginRequest;
import com.sample.jwtsecurity.dto.SignupRequest;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {

    void register(SignupRequest req);
    AuthResponse login(LoginRequest req);
}
