package com.example.myapplication;

public class SilverCard extends DiscountSystem {
    @Override
    public double apply(double total) {
        return net(total, 0.05);
    }
}
