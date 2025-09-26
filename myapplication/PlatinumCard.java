package com.example.myapplication;

public class PlatinumCard extends DiscountSystem {
    @Override
    public double apply(double total) {
        return net(total, 0.15);
    }
}
