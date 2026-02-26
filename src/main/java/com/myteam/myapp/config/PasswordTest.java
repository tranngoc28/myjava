package com.myteam.myapp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class PasswordTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void test() {
        String raw = "password123";
        String hash = passwordEncoder.encode(raw);
        System.out.println("BCrypt HASH = " + hash);
    }
}
