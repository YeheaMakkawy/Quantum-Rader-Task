package com.mycompany.quantumradar;


import com.mycompany.quantumradar.Observation;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.Rule to edit this template
 */


/**
 *
 * @author hyper
 */
public interface Rule {

    Violation check(Observation observation);

}
