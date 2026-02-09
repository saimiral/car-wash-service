package com.example.carwash.repository;

import com.example.carwash.entity.CarWashService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository
        extends JpaRepository<CarWashService, Long> {
}
