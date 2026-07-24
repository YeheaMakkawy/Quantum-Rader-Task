package com.mycompany.quantumradar;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hyper
 */
import com.mycompany.quantumradar.CarType;
import java.time.LocalDate;

public class Observation {

    private String plateNumber;
    private LocalDate date;
    private CarType carType;
    private int speed;
    private boolean seatBelt;

    public Observation(String plateNumber, LocalDate date,
                       CarType carType, int speed, boolean seatBelt) {

        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatBelt = seatBelt;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDate getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatBelt() {
        return seatBelt;
    }

}
