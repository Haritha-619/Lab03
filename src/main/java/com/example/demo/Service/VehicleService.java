package com.example.demo.Service;

import com.example.demo.Model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleService {

    public List<Vehicle> getServicesByYear(int year);
    public Optional<Vehicle> getTypeById(long id);

    public void deleteServicesByYear(int year);
}