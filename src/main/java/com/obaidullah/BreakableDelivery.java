package com.obaidullah;

public class BreakableDelivery {
    double price;
    double extraFee;

    public BreakableDelivery(double price, double extraFee) {
        this.price = price;
        this.extraFee = extraFee;
    }

    public BreakableDelivery() {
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
