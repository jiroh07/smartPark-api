package com.sample.smartpark.smartparkapi.repository;

import com.sample.smartpark.smartparkapi.model.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLotRepo extends JpaRepository<ParkingLot, String> {


}
