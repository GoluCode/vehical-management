package com.model.service;

import com.model.Car;
import com.model.exceptions.ModelException;
import com.model.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class VehicleServiceImpl implements VehicleService{

    @Autowired
    private VehicleRepository repo;

    @Override
    public boolean addVehicle(List<Car> carList) {
        List<Car> validCars = new ArrayList<>();
        List<String> invalidCarsInfo = new ArrayList<>();

        for (Car c : carList) {
            List<String> missingFields = new ArrayList<>();

            // null checking point
            if (c.getId() == null) missingFields.add("id");
            if (c.getMake() == null) missingFields.add("make");
            if (c.getModel() == null) missingFields.add("model");
            if (c.getManufactureYear() == null) missingFields.add("manufactureYear");
            if (c.getColor() == null) missingFields.add("color");

            // checking esisting id
            if(repo.existsById(c.getId())){
                throw new RuntimeException(ModelException.EXISTING);
            }

            if (missingFields.isEmpty()) {
                validCars.add(c);
            } else {
                invalidCarsInfo.add("Car ID: " + c.getId() + " → Missing fields: " + missingFields);
            }
        }

        if (!invalidCarsInfo.isEmpty()) {
            throw new IllegalArgumentException("Invalid cars found:\n" + String.join("\n", invalidCarsInfo));
        }



        return !validCars.isEmpty() && repo.saveAll(validCars) != null;
    }


    @Override
    public List<Car> getAllVehicle() {
        return repo.findAll();
    }

    @Override
    public Car getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public boolean deleteVehicleRecord(Integer id) {
        if(repo.getById(id) != null ){
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean editVehicle(Integer id, List<Car> car) {
        if(repo.existsById(id)){
            return repo.saveAll(car) != null ;
        }
        return false;
    }
}
