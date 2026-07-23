package org.example.model;

import java.util.List;

public class TrafficFine {

    private final String plateNumber;
    private final List<TrafficViolation> violations;
    private final double totalAmount;

    public TrafficFine(String plateNumber, List<TrafficViolation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
        this.totalAmount = violations.stream().mapToDouble(TrafficViolation::getFineAmount).sum();
    }

    public String getPlateNumber() { return plateNumber; }
    public List<TrafficViolation> getViolations() { return violations; }
    public double getTotalAmount() { return totalAmount; }

    public void printFine() {
        System.out.println("Traffic fine for car " + plateNumber);
        System.out.println("Total amount: " + totalAmount + " EGP");
        System.out.println("Violations:");
        violations.forEach(System.out::println);
    }


}
