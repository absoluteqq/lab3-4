package org.example.model;

import org.example.model.enums.MoodType;
import org.example.model.enums.SexType;

public class Ponchik extends Shorty {
    public Ponchik(Position position) {
        super("Ponchik", 15f, SexType.MALE, MoodType.HAPPY, 89, position);
    }

    public void roll() {
        System.out.println("Ponchik rolls a bit along the quay.");
    }
}
