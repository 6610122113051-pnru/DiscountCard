package com.example.myapplication;

public class DiscountSystem {
    public double apply(double total) {
        return total;
    }
    public double net(double total, double rate) {
        return total * (1.0 - rate);
    }
}
