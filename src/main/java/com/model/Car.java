package com.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.model.validations.StrictIntegerDeserializer;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
public class Car {
    @Id
    @JsonDeserialize(using = StrictIntegerDeserializer.class)
    private Integer id;

    @Column
    private String make;

    @Column
    private String model;

    @Column
    private Integer manufactureYear;

    @Column
    private String color;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getManufactureYear() {
        return manufactureYear;
    }

    public void setManufactureYear(Integer year) {
        this.manufactureYear = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
