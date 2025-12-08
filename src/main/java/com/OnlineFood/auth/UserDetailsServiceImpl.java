
package com.OnlineFood.auth;

import com.OnlineFood.Dao.UsersRepo;
import com.OnlineFood.Model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsersRepo userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Users u = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                u.getEmail(),
                u.getPassword(),
                Collections.emptyList()
        );
    }

    public void saveUser(RegisterRequest req) {

        Users u = new Users();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setRole(req.getRole());

        // Correct password field
        u.setPassword(encoder.encode(req.getPassword()));

        userRepository.save(u);
    }
}
