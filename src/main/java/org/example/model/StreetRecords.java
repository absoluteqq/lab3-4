package org.example.model;

import java.util.List;

public record StreetRecords(
        String name,
        List<Building> buildings,
        List<Attraction> attractions,
        List<Transport> transports) {}
