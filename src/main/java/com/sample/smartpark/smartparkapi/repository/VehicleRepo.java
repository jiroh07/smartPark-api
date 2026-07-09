package com.sample.smartpark.smartparkapi.repository;


import com.sample.smartpark.smartparkapi.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepo extends JpaRepository<Vehicle,String>{


}
