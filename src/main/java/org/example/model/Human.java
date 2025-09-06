package org.example.model;

import org.example.model.enums.MoodType;
import org.example.model.enums.SexType;

import java.util.Objects;

public abstract class Human extends PhysicalObject {
    private final String name;
    private final float mass;
    private final SexType sex;
    private MoodType mood;

    protected Human(String name, float mass, SexType sex, MoodType mood, Position position) {
        super(position);
        this.name = Objects.requireNonNull(name);
        this.mass = mass;
        this.sex = Objects.requireNonNull(sex);
        this.mood = Objects.requireNonNull(mood);
    }

    @Override public String getName() { return name; }
    public float getMass() { return mass; }
    public SexType getSex() { return sex; }
    public MoodType getMood() { return mood; }
    public void setMood(MoodType mood) { this.mood = Objects.requireNonNull(mood); }

    public void breathe() { System.out.printf("%s takes a breath of sea air.%n", name); }
    public void blink()   { System.out.printf("%s blinks, squinting at the sun.%n", name); }
}
