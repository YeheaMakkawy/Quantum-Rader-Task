package com.mycompany.quantumradar;


import com.mycompany.quantumradar.Observation;
import com.mycompany.quantumradar.CarType;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hyper
 */
public class PrivateSpeedRule implements Rule {

    @Override
    public Violation check(Observation observation) {

        if (observation.getCarType() == CarType.PRIVATE
                && observation.getSpeed() > 80) {

            return new Violation(
                    "Speed of " + observation.getSpeed()
                    + " exceeded max allowed 80",
                    300
            );
        }

        return null;
    }

}
