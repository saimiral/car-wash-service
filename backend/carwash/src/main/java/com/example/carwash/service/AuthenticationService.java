package com.example.carwash.service;

import com.example.carwash.dto.Login;
import com.example.carwash.dto.Register;
import com.example.carwash.entity.Role;
import com.example.carwash.entity.User;
import com.example.carwash.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(Register reg) {
        User user = new User();
        user.setUsername(reg.getUsername());
        user.setPassword(passwordEncoder.encode(reg.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public User login(Login reg) {
        User user = userRepository.findByUsername(reg.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(reg.getPassword(), user.getPassword())){
            throw new RuntimeException("Wrong password");
        }

        return user;
    }
}
