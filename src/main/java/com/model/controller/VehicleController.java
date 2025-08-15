package com.model.controller;

import com.model.Car;
import com.model.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VehicleController {

    @Autowired
    private VehicleService service;
    //add comments to understand this method
    @PostMapping("/add")
    public boolean addVehicle(@Validated @RequestBody List<Car> car) {
        return service.addVehicle(car);
    }


    @GetMapping(value = "/getAll")
    public List<Car> getAll() {
        return service.getAllVehicle();
    }

    @GetMapping(value = "/getById/{id}")
    public Car getvehicle(@PathVariable Integer id) {
        return service.getById(id);
    }

    @DeleteMapping(value = "/remove/{id}")
    public boolean removeById(@PathVariable Integer id) {
        return service.deleteVehicleRecord(id);
    }

    @PutMapping(value = "/edit/{id}")
    public String editvehicle(@PathVariable Integer id, @RequestBody List<Car> car) {
        if (service.editVehicle(id,car)) {
            return "Values updated successfully";
        }
        return "Error Found";
    }
    //remove this
    @GetMapping(value = "/controller")
    public String getController(){
        return "Getting Controller";
    }
}