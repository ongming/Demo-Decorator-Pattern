package com.Demo.Decorator;
import com.Demo.Beverage;

public class Pearl extends ToppingDecorator {
    public Pearl(Beverage b) { super(b); }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Trân châu";
    }

    @Override
    public double cost() {
        return beverage.cost() + 5000;
    }
}
