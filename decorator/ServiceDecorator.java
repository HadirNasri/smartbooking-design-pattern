package com.smartbooking.decorator;

public abstract class ServiceDecorator implements IService {

    protected final IService baseService;

    protected ServiceDecorator(IService baseService) {
        this.baseService = baseService;
    }
}
