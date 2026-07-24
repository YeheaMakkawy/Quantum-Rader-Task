package com.mycompany.quantumradar;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hyper
 */
import com.mycompany.quantumradar.Observation;
import com.mycompany.quantumradar.Fine;
import java.util.ArrayList;
import java.util.HashMap;

public class QuRadar {

    private ArrayList<Rule> rules;
    private ArrayList<Fine> fines;

    public QuRadar() {
        rules = new ArrayList<>();
        fines = new ArrayList<>();
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void observe(Observation observation) {

        Fine fine = new Fine(observation.getPlateNumber());

        for (Rule rule : rules) {

            Violation violation = rule.check(observation);

            if (violation != null) {
                fine.addViolation(violation);
            }

        }

        if (!fine.getViolations().isEmpty()) {
            fines.add(fine);
            fine.printFine();
        }

    }

    public void getAllPossibleFines() {

        System.out.println("All Fines");

        for (Fine fine : fines) {
            System.out.println(fine.getPlateNumber()
                    + " -> "
                    + fine.getTotalAmount()
                    + " EGP");
        }

    }

    public void getAllViolatedRules() {

        HashMap<String, Integer> map = new HashMap<>();

        for (Fine fine : fines) {

            for (Violation violation : fine.getViolations()) {

                String key = violation.getDescription();

                if (map.containsKey(key)) {
                    map.put(key, map.get(key) + 1);
                } else {
                    map.put(key, 1);
                }

            }

        }

        System.out.println("\nViolated Rules:");

        for (String key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }

    }

}
