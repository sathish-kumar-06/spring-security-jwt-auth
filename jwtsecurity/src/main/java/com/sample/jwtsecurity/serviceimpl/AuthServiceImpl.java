package com.sample.jwtsecurity.serviceimpl;

import com.sample.jwtsecurity.dto.AuthResponse;
import com.sample.jwtsecurity.dto.LoginRequest;
import com.sample.jwtsecurity.dto.SignupRequest;
import com.sample.jwtsecurity.entity.Role;
import com.sample.jwtsecurity.entity.UserEntity;
import com.sample.jwtsecurity.repository.UserRepository;
import com.sample.jwtsecurity.security.CustomUserDetails;
import com.sample.jwtsecurity.security.JwtTokenProvider;
import com.sample.jwtsecurity.service.AuthService;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Data
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtTokenProvider jwt;

    @Override
    public void register(SignupRequest req) {
        if (repo.findByEmailId(req.getEmailId()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        UserEntity user = new UserEntity();
        user.setUserName(req.getUserName());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setMobileNo(req.getMobileNo());
        user.setEmailId(req.getEmailId());

        repo.save(user);
    }

    @Override
    public AuthResponse login(LoginRequest req) {
        UserEntity user = repo.findByEmailId(req.getEmailId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid credentials"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwt.generateToken(
                new CustomUserDetails(user));

        return new AuthResponse(token);
    }
}
