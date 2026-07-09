package com.sample.smartpark.smartparkapi.controller;

import com.sample.smartpark.smartparkapi.model.ParkingLot;
import com.sample.smartpark.smartparkapi.repository.ParkingLotRepo;
import org.springframework.web.bind.annotation.*;
import com.sample.smartpark.smartparkapi.service.ParkService;

@RestController
@RequestMapping("/api/lots")
public class ParkingController {

    private final ParkingLotRepo repository;
    private final ParkService service;

    public ParkingController(ParkingLotRepo repository, ParkService service) {
        this.repository = repository;
        this.service = service;
    }

    @PostMapping
    public ParkingLot createLot(@RequestBody ParkingLot lot) {
        return repository.save(lot);
    }

    @GetMapping("/{id}")
    public ParkingLot getLot(@PathVariable String id) {
        return repository.findById(id).orElseThrow();
    }

    @PostMapping("/checkin")
    public String checkIn(@RequestParam String lotId, @RequestParam String plate) {
        return service.checkIn(lotId, plate);
    }

    @PostMapping("/checkout")
    public String checkOut(@RequestParam String plate) {
        return service.checkOut(plate);
    }

}
