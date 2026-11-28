package com.Self.StartUp.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {

    private String message;
    private String token;
    private String mobile;
    private String role;

    public LoginResponse(String message, String token,
                         String mobile, String role) {

        this.message = message;
        this.token = token;
        this.mobile = mobile;
        this.role = role;
    }
}