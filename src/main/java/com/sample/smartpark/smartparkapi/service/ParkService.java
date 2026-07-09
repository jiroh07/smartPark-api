package com.sample.smartpark.smartparkapi.service;

import com.sample.smartpark.smartparkapi.model.*;
import com.sample.smartpark.smartparkapi.repository.*;
import org.springframework.stereotype.Service;

@Service
public class ParkService {

    private final ParkingLotRepo lotRepo;
    private final VehicleRepo vehicleRepo;
    private final ParkRecordRepo recordRepo;

    public ParkService(ParkingLotRepo lotRepo, VehicleRepo vehicleRepo,ParkRecordRepo recordRepo) {
        this.lotRepo = lotRepo;
        this.vehicleRepo = vehicleRepo;
        this.recordRepo = recordRepo;
    }

    public String checkIn(String lotId, String plate) {

        ParkingLot lot = lotRepo.findById(lotId).orElseThrow();
        Vehicle vehicle = vehicleRepo.findById(plate).orElseThrow();

        if (lot.getOccupancy() >= lot.getCapacity()) {
            return "Full parking lot";
        }
        if (recordRepo.findByVehiclePlateAndActive(plate,true) != null) {
            return "Vehicle checked in already";
        }

        ParkRecord record = new ParkRecord();
        record.setLotId(lotId);
        record.setVehiclePlate(plate);
        record.setActive(true);
        recordRepo.save(record);

        lot.setOccupancy(lot.getOccupancy() + 1);
        lotRepo.save(lot);

        return "Checked in successful";
    }

    public String checkOut(String plate) {

        ParkRecord record = recordRepo.findByVehiclePlateAndActive(plate,true);
        if (record == null) {
            return "Vehicle not found";
        }

        ParkingLot lot = lotRepo.findById(record.getLotId()).orElseThrow();
        record.setActive(false);
        recordRepo.save(record);

        lot.setOccupancy(lot.getOccupancy() - 1);
        lotRepo.save(lot);

        return "Checked out successful";
    }


}
