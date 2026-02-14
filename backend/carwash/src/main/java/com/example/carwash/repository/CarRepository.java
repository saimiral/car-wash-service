package com.example.carwash.repository;

import com.example.carwash.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository
        extends JpaRepository<Car, Long> {
}

