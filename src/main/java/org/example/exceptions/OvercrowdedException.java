package org.example.exceptions;

public class OvercrowdedException extends Exception {
    private final String place;

    public OvercrowdedException(String place) { this.place = place; }

    @Override
    public String getMessage() {
        return "Too a lot of visitors " + place;
    }
}
