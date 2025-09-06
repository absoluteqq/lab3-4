package org.example.model;

import org.example.exceptions.NoFuelRuntimeException;
import org.example.model.enums.TransportType;

import java.util.Objects;

public abstract class Transport extends PhysicalObject {
    private final String name;
    private final int capacity;
    private int fuel;
    private final TransportType type;
    private final String countryOfOrigin;

    protected Transport(String name, int capacity, int fuel, TransportType type, String countryOfOrigin, Position position) {
        super(position);
        if (capacity < 0) throw new IllegalArgumentException("capacity < 0");
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
        this.fuel = fuel;
        this.type = Objects.requireNonNull(type);
        this.countryOfOrigin = Objects.requireNonNull(countryOfOrigin);
    }

    @Override public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public int getFuel() { return fuel; }
    public void setFuel(int fuel) { this.fuel = Math.max(0, fuel); }
    public TransportType getType() { return type; }
    public String getCountryOfOrigin() { return countryOfOrigin; }

    public void start() {
        System.out.println("Command completed: \"start\"");
        if (fuel <= 0) throw new NoFuelRuntimeException(getName());
    }
    public void stop()  { System.out.println("Command completed: \"stop\""); }
}

