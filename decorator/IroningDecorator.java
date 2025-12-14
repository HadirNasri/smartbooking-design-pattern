package com.smartbooking.decorator;

public class IroningDecorator extends ServiceDecorator {

    public IroningDecorator(IService baseService) {
        super(baseService);
    }

    @Override
    public double cost() {
        return baseService.cost() + 10.0;
    }

    @Override
    public String getDescription() {
        return baseService.getDescription() + " + Repassage";
    }
}
