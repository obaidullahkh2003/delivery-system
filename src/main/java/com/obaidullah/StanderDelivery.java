package com.obaidullah;

public class StanderDelivery {
    double price;
    double extraFee;

    public StanderDelivery(double price, double extraFee) {
        this.price = price;
        this.extraFee = extraFee;
    }

    public StanderDelivery() {
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getExtraFee() {
        return extraFee;
    }

    public void setExtraFee(double extraFee) {
        this.extraFee = extraFee;
    }
}
