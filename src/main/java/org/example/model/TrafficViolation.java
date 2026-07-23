package org.example.model;

public class TrafficViolation {

    private String description;

    private double fineAmount;

    private String rule;

    public TrafficViolation(String description, double fineAmount,String rule) {
        this.description = description;
        this.fineAmount = fineAmount;
        this.rule = rule;
    }

    public String getDescription() {
        return description;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public String getRuleName() {
        return rule;
    }

    public String toString() {
        return "-" + description + ": " + fineAmount + " EGP";
    }
}
