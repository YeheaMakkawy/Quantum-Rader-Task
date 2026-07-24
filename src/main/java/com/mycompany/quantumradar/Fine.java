package com.mycompany.quantumradar;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hyper
 */
import java.util.ArrayList;

public class Fine {

    private String plateNumber;
    private ArrayList<Violation> violations;

    public Fine(String plateNumber) {
        this.plateNumber = plateNumber;
        violations = new ArrayList<>();
    }

    public void addViolation(Violation violation) {
        violations.add(violation);
    }

    public int getTotalAmount() {

        int total = 0;

        for (Violation v : violations) {
            total += v.getFee();
        }

        return total;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public ArrayList<Violation> getViolations() {
        return violations;
    }

    public void printFine() {

        System.out.println("Traffic for car " + plateNumber);
        System.out.println("Total amount: " + getTotalAmount() + " EGP");
        System.out.println("Violations:");

        for (Violation v : violations) {
            System.out.println("- " + v.getDescription() + " : " + v.getFee() + " EGP");
        }

        System.out.println();
    }

}
