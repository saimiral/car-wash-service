package com.example.carwash.service;

import com.example.carwash.dto.BookAppointmentRequest;
import com.example.carwash.entity.Appointment;
import com.example.carwash.entity.AppointmentStatus;
import com.example.carwash.entity.CarWashService;
import com.example.carwash.entity.User;
import com.example.carwash.repository.AppointmentRepository;
import com.example.carwash.repository.ServiceRepository;
import com.example.carwash.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;

    public Appointment bookAppointment(BookAppointmentRequest req, User user) {

        CarWashService service = serviceRepository.findById(req.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        if(appointmentRepository.existsByAppointmentDateAndAppointmentTime(req.getDate(), req.getTime())){
            throw new RuntimeException("This timeslot is not available");
        }

        Appointment appointment = new Appointment();

        appointment.setUser(user);
        appointment.setCarWashService(service);
        appointment.setAppointmentDate(req.getDate());
        appointment.setAppointmentTime(req.getTime());
        appointment.setStatus(AppointmentStatus.PENDING);

        return appointmentRepository.save(appointment);
    }

    public void cancelAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if(appointment.getStatus() == AppointmentStatus.CANCELLED){
            throw new RuntimeException("Appointment has already been cancelled");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }

    public List<Appointment> getMyAppointments(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return appointmentRepository.findByUserId(user.getId());
    }

    public List<Appointment> getAllAppointments(){
        return appointmentRepository.findAll();
    }
}
