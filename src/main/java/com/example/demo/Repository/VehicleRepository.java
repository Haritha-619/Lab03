package com.example.demo.Repository;

import com.example.demo.Model.Vehicle;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
    List<Vehicle> findByYear(int year);

    @Transactional
    void deleteByYear(int year);
}
