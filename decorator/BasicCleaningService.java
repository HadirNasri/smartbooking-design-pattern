package com.smartbooking.decorator;

public class BasicCleaningService implements IService {

    @Override
    public double cost() {
        return 30.0;
    }

    @Override
    public String getDescription() {
        return "Nettoyage de base";
    }
}
