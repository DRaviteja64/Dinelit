package com.Self.StartUp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.Self.StartUp.Request.LoginRequest;
import com.Self.StartUp.Response.LoginResponse;
import com.Self.StartUp.Security.JwtService;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public LoginResponse login(LoginRequest request) {

        // 1. Authenticate mobile and password
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getMobile(),
                                request.getPassword()
                        )
                );

        // 2. Get authenticated user
        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        // 3. Get role FIRST
        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        // 4. Generate JWT with BOTH mobile and role
        String token = jwtService.generateToken(
                userDetails.getUsername(),
                role
        );

        // 5. Return response
        return new LoginResponse(
                "Login successful",
                token,
                userDetails.getUsername(),
                role
        );
    }
}
