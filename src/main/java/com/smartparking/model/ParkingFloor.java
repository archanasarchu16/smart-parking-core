
package com.smartparking.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingFloor {

    private final int floorNumber;
    private final List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber) {

        if (floorNumber <= 0) {
            throw new IllegalArgumentException(
                    "Floor number must be positive"
            );
        }

        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();

        // Create 12 car slots
        for (int i = 1; i <= 12; i++) {
            String slotId = String.format(
                    "B%d-C%02d", floorNumber, i
            );

            slots.add(
                    new ParkingSlot(slotId, VehicleType.CAR)
            );
        }

        // Create 8 bike slots
        for (int i = 1; i <= 8; i++) {
            String slotId = String.format(
                    "B%d-B%02d", floorNumber, i
            );

            slots.add(
                    new ParkingSlot(slotId, VehicleType.BIKE)
            );
        }
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSlot> getSlots() {
        return Collections.unmodifiableList(slots);
    }

    public int getTotalSlots() {
        return slots.size();
    }

    public long getAvailableSlots() {
        return slots.stream()
                .filter(ParkingSlot::isAvailable)
                .count();
    }

    public long getOccupiedSlots() {
        return getTotalSlots() - getAvailableSlots();
    }
}

