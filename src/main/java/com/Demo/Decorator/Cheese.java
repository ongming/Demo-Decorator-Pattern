package com.Demo.Decorator;
import com.Demo.Beverage;

public class Cheese extends ToppingDecorator {
    public Cheese(Beverage b) { super(b); }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Cheese";
    }

    @Override
    public double cost() {
        return beverage.cost() + 10000;
    }
}
