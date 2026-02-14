package com.example.carwash.controller;

import com.example.carwash.dto.BookAppointmentRequest;
import com.example.carwash.entity.Appointment;
import com.example.carwash.repository.AppointmentRepository;
import com.example.carwash.security.CustomUserDetails;
import com.example.carwash.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final AppointmentRepository appointmentRepository;

    @GetMapping
    public List<Appointment> getAll(){
        return appointmentRepository.findAll();
    }

    @PostMapping
    public Appointment book(@RequestBody BookAppointmentRequest req, @AuthenticationPrincipal CustomUserDetails userDetails){
        return appointmentService.bookAppointment(req, userDetails.getUser());
    }

    @PutMapping("/{id}/cancel")
    public void cancel(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
    }

    @GetMapping("/my")
    public List<Appointment> myAppointments(){
        return appointmentService.getMyAppointments();
    }

    @GetMapping("/all")
    public List<Appointment> adminGetAll(){
        return appointmentService.getAllAppointments();
    }
}
