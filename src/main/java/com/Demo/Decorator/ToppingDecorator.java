package com.Demo.Decorator;

import com.Demo.Beverage;

public abstract class ToppingDecorator implements Beverage {
    protected Beverage beverage; // Lưu tham chiếu đến "lõi" bên trong

    public ToppingDecorator(Beverage b) {
        this.beverage = b;

    }
}
