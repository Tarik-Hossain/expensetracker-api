package com.example.expensetracker.security;

import java.util.Date;
import java.util.function.Function;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    // Store secret/expiry in application properties
    public String extractUsername(String token) { /* parse & return subject */ return null; }
    public boolean isTokenValid(String token, UserDetails user) { /* validate */ return true; }
    public String generateToken(UserDetails user) { /* build token */ return ""; }
}
