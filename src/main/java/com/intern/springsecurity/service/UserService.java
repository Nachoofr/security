package com.intern.springsecurity.service;

import com.intern.springsecurity.model.User;
import com.intern.springsecurity.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    AuthenticationManager authManager;

    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
       return userRepo.save(user);
    }

    public String verify(User user) {
        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword()));
        if (authentication.isAuthenticated()) {
            return "user verified";
        }
        return "failure";
    }
}
