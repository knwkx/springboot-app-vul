package com.acme.shipment;

public class Shipment {
    private String destination;
    private int weightKg;

    public Shipment() {
    }

    public Shipment(String destination, int weightKg) {
        this.destination = destination;
        this.weightKg = weightKg;
    }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public int getWeightKg() { return weightKg; }
    public void setWeightKg(int weightKg) { this.weightKg = weightKg; }
}
