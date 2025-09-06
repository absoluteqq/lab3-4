package org.example.model;

import org.example.model.enums.TransportType;

public class Car extends Transport {
    public Car(Position position) {
        super("car", 4, 89, TransportType.CAR, "Germany", position);
    }

    public void drift() {
        System.out.println("The car rolls a little forward along the quay.");
    }

    @Override
    public void start() {
        System.out.println("The car engine hums at the entrance to the Food Station.");
    }

    @Override
    public void stop() {
        System.out.println("The car stops by the entrance.");
    }
}
