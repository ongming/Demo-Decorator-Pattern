package com.Demo;

public class MilkTea implements Beverage {
    @Override
    public String getDescription() {
        return "Trà sữa truyền thống";
    }

    @Override
    public double cost() {
        return 30000;
    }
}