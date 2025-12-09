package com.example.demo.Service.impl;

import com.example.demo.Model.Vehicle;
import com.example.demo.Repository.VehicleRepository;
import com.example.demo.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {
    @Autowired
    VehicleRepository repository;
    @Override
    public List<Vehicle> getServicesByYear(int year) {
        return repository.findByYear(year);
    }

    @Override
    public Optional<Vehicle> getTypeById(long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteServicesByYear(int year) {
        repository.deleteByYear(year);
    }
}