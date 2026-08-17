package com.santosh.solid.openclosed;

public class VipDiscount implements  DiscountStrategy{
    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.01;
    }
}
