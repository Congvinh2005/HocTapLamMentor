package com.springmasterclass.study.controller;

import com.springmasterclass.study.security.jwt.JwtService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class TestAuthController {

    JwtService jwtService;
    UserDetailsService userDetailsService;

    @GetMapping("/token")
    public String getToken(){
        UserDetails user = userDetailsService.loadUserByUsername("admin");
        return jwtService.generateToken(user);
    }
}
