package com.Demo.Decorator;
import com.Demo.Beverage;

public class EggPudding extends ToppingDecorator {
    public EggPudding(Beverage b) { super(b); }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Trứng sữa";
    }

    @Override
    public double cost() {
        return beverage.cost() + 7000;
    }
}
