package com.sample.jwtsecurity.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String emailId;
    private String password;
}
