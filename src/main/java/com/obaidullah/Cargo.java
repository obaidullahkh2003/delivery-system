package com.obaidullah;

public class Cargo {
    private String customerName;
    private String address;
    private double distance;
    private String deliveryType;

    public Cargo(String customerName, String address, double distance, String deliveryType) {
        this.customerName = customerName;
        this.address = address;
        this.distance = distance;
        this.deliveryType = deliveryType;
    }

    public Cargo() {
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }
}
