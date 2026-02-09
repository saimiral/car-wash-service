package com.example.carwash.controller;

import com.example.carwash.entity.CarWashService;
import com.example.carwash.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceRepository repo;

    public ServiceController(ServiceRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<CarWashService> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public CarWashService create(@RequestBody CarWashService service) {
        return repo.save(service);
    }


}
