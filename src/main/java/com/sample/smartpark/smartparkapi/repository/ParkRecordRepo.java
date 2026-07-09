package com.sample.smartpark.smartparkapi.repository;

import com.sample.smartpark.smartparkapi.model.ParkRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkRecordRepo extends JpaRepository<ParkRecord, Long> {

    List<ParkRecord> findByLotIdAndActive(String lotId, boolean active);
    ParkRecord findByVehiclePlateAndActive(String vehiclePlate, boolean active);
}
