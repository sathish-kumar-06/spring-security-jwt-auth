package com.sample.jwtsecurity.dto;

import lombok.Data;

@Data
public class SignupRequest {

    private String userName;
    private String emailId;
    private String password;
    private long mobileNo;

}
