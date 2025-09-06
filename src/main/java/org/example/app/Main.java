package org.example.app;

import org.example.exceptions.*;
import org.example.model.*;
import org.example.model.enums.AttractionType;
import org.example.model.enums.BuildingType;

import java.util.List;
import java.util.Random;

public class Main {

    private static final long PAUSE = 1000;

    public static void main(String[] args) {
        Random rnd = new Random();

        FoodStation foodStation = new FoodStation(new Position(10, 5));
        Car car = new Car(new Position(4, 5));
        Ponchik ponchik = new Ponchik(new Position(2, 5));
        Waiter waiter = new Waiter(new Position(10, 5));

        Attraction carousel = new Attraction("Carousel", 12, AttractionType.CAROUSEL, new Position(12, 5)) { };

        StreetRecords street = new StreetRecords(
                "Los-Paganos",
                List.of(foodStation),
                List.of(carousel),
                List.of(car)
        );

        System.out.println("The largest and most beautiful street of " + street.name() + " stretched along the shoreline."); pause();
        System.out.print("On one side of the street there are buildings: "); pause();
        for (BuildingType type : BuildingType.values()) {
            System.out.print(type + ", ");
        }
        System.out.println();
        pause();

        System.out.print("On the other side by the sea there are attractions: ");
        for (AttractionType type : AttractionType.values()) {
            System.out.print(type + ", ");
        }
        System.out.println();
        pause();

        ponchik.breathe(); pause();
        ponchik.blink();   pause();
        ponchik.walk();    pause();

        System.out.println("After a stroll, Ponchik stops near a small building with a sign 'Food Station'.");
        moveTo(car, new Position(9, 5));
        car.start(); pause(); 

        System.out.println("He stops the car by the entrance and gives a signal.");
        waiter.getAnOrder();  pause();
        foodStation.serve(ponchik); pause();

        if (rnd.nextBoolean()) {
            try {
                System.out.println("Ponchik decides to step onto the open veranda for a moment.");
                foodStation.enter(ponchik); pause();
                ponchik.smallStep();        pause();
                foodStation.exit(ponchik);  pause();
            } catch (OvercrowdedException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        } else {
            System.out.println("Convenient: you can have lunch without leaving the car.");
            car.drift(); pause();
        }

        System.out.println("Nearby the sea swings and the carousel are working.");
        carousel.work();  pause();
        ponchik.roll();   pause();
        moveTo(ponchik, new Position(12, 5)); pause();
        carousel.stop();  pause();

        System.out.println("Later, the car tries to start again...");
        car.setFuel(0);
        try {
            car.start();
        } catch (NoFuelRuntimeException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }

        car.stop();
    }



    private static void pause() {
        try { Thread.sleep(PAUSE); } catch (InterruptedException ignored) {}
    }

    private static void moveTo(PhysicalObject obj, Position pos) {
        obj.setPosition(pos);
        System.out.println(obj.getClass().getSimpleName() + " moved to " + pos);
        pause();
    }
}

