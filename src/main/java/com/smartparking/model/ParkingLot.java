
package com.smartparking.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {

    private final List<ParkingFloor> floors;

    public ParkingLot(int numberOfFloors) {

        if (numberOfFloors <= 0) {
            throw new IllegalArgumentException(
                    "Number of floors must be positive"
            );
        }

        this.floors = new ArrayList<>();

        for (int i = 1; i <= numberOfFloors; i++) {
            floors.add(new ParkingFloor(i));
        }
    }

    public List<ParkingFloor> getFloors() {
        return Collections.unmodifiableList(floors);
    }

    public int getTotalSlots() {
        int total = 0;

        for (ParkingFloor floor : floors) {
            total += floor.getTotalSlots();
        }

        return total;
    }

    public long getAvailableSlots() {
        long available = 0;

        for (ParkingFloor floor : floors) {
            available += floor.getAvailableSlots();
        }

        return available;
    }

    public long getOccupiedSlots() {
        return getTotalSlots() - getAvailableSlots();
    }
}
