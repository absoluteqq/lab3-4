package org.example.model;

import org.example.model.enums.MoodType;
import org.example.model.enums.SexType;

public class Shorty extends Human {
    private final int height;

    public Shorty(String name, float mass, SexType sex, MoodType mood, int height, Position position) {
        super(name, mass, sex, mood, position);
        this.height = height;
    }

    public int getHeight() { return height; }

    public void walk() {
        System.out.printf("%s strolls along the embankment and watches the swimmers.%n", getName());
    }

    public void smallStep() {
        System.out.printf("%s makes a small step on the veranda.%n", getName());
    }
}
