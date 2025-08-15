package com.model.service;

import com.model.Car;

import java.util.List;

public interface VehicleService {
    boolean addVehicle(List<Car> car);
    List<Car> getAllVehicle();
    Car getById(Integer id);
    boolean deleteVehicleRecord(Integer id);
    boolean editVehicle(Integer id,List<Car> car);
}
