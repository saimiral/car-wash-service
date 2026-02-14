package com.example.carwash;

import com.example.carwash.entity.CarWashService;
import com.example.carwash.entity.Role;
import com.example.carwash.entity.User;
import com.example.carwash.repository.ServiceRepository;
import com.example.carwash.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

// Class to preload ADMIN user and services

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner loadData() {
        return args -> {

            if(userRepository.count() == 0){

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
            }

            if(serviceRepository.count() == 0){

                serviceRepository.save(new CarWashService("Outside wash",15));
                serviceRepository.save(new CarWashService("Inside wash",20));
                serviceRepository.save(new CarWashService("Full wash",30));
            }
        };
    }
}

