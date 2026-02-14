package com.example.carwash.repository;

import com.example.carwash.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserId(Long userId);
    boolean existsByAppointmentDateAndAppointmentTime(LocalDate date, LocalTime time);
}
