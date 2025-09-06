package org.example.model;

import org.example.model.enums.MoodType;
import org.example.model.enums.SexType;

public class Waiter extends Shorty {
    public Waiter(Position position) {
        super("Waiter", 7f, SexType.FEMALE, MoodType.TIRED, 100, position);
    }

    public void getAnOrder() {
        System.out.println("Waiter rushes out from the Food Station and takes the order at the car window.");
    }
}

