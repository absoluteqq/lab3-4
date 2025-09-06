package org.example.exceptions;

public class NoFuelRuntimeException extends RuntimeException {
    private final String transport;

    public NoFuelRuntimeException(String transport) { this.transport = transport; }

    @Override
    public String getMessage() {
        return "There are not fuel more: " + transport;
    }
}
