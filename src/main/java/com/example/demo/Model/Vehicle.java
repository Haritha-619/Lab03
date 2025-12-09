package com.example.demo.Model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "vehicles")

public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "type",nullable = false)
    private String type;
    @Column(name = "brand",nullable = false)
    private String brand;
    @Column(name = "model",nullable = false)
    private String model;
    @Column(name = "year",nullable = false)
    private int year;

    public int getYear() {
        return year;
    }

    public long getId() {
        return id;
    }

    public String getbrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getType() {
        return type;
    }
}
