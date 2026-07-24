package com.mycompany.quantumradar;


import com.mycompany.quantumradar.Rule;
import com.mycompany.quantumradar.Observation;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hyper
 */

public class SeatbeltRule implements Rule {

    @Override
    public Violation check(Observation observation) {

        if (!observation.isSeatBelt()) {
            return new Violation(
                    "Seatbelt not fastened",
                    100
            );
        }

        return null;
    }

}
