package com.model.repository;

import com.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Car,Integer> {

}
