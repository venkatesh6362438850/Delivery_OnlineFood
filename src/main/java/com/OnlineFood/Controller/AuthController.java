package com.OnlineFood.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.OnlineFood.Dao.UsersRepo;
import com.OnlineFood.Model.Users;
import com.OnlineFood.Service.CustomUserDetailsService;
import com.OnlineFood.config.JwtService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsersRepo userRepo;

    // ---------------- LOGIN -----------------
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.get("email"),
                        request.get("password")
                )
        );

        UserDetails user = userDetailsService.loadUserByUsername(request.get("email"));

        // FIXED — pass UserDetails instead of username
        String token = jwtService.generateToken(user);

        Map<String, String> response = new HashMap<>();
        response.put("jwt", token);
        return response;
    }

    // ---------------- REGISTER -----------------
    @PostMapping("/register")
    public Users register(@RequestBody Users user) {

        // FIXED — use correct passwordHash field
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepo.save(user); // FIXED — use injected repo
    }
}
