/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quantumradar;

/**
 *
 * @author hyper
 */
import java.time.LocalDate;
public class QuantumRadar {

     public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        radar.addRule(new SeatbeltRule());
        radar.addRule(new PrivateSpeedRule());
        radar.addRule(new TruckSpeedRule());

        Observation car1 = new Observation(
                "ABC1234",
                LocalDate.now(),
                CarType.PRIVATE,
                94,
                false
        );

        Observation car2 = new Observation(
                "XYZ555",
                LocalDate.now(),
                CarType.TRUCK,
                70,
                true
        );

        Observation car3 = new Observation(
                "MMM111",
                LocalDate.now(),
                CarType.PRIVATE,
                60,
                true
        );

        radar.observe(car1);
        radar.observe(car2);
        radar.observe(car3);

        radar.getAllPossibleFines();

        System.out.println();

        radar.getAllViolatedRules();

    }
}
