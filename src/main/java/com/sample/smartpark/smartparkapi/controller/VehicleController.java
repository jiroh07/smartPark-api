package com.sample.smartpark.smartparkapi.controller;

import com.sample.smartpark.smartparkapi.model.Vehicle;
import com.sample.smartpark.smartparkapi.repository.VehicleRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleRepo repository;

    public VehicleController(VehicleRepo repository) {
        this.repository = repository;
    }

    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return repository.save(vehicle);
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }
}
