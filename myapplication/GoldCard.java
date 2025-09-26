package com.example.myapplication;

public class GoldCard extends DiscountSystem {
    @Override
    public double apply(double total) {
        return net(total, 0.10);
    }
}
