
package com.smartparking.strategy;

import com.smartparking.model.ParkingFloor;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;

import java.util.Optional;

public class FirstAvailableStrategy
        implements SlotAllocationStrategy {

    @Override
    public Optional<ParkingSlot> findSlot(
            ParkingLot parkingLot,
            Vehicle vehicle) {

        if (parkingLot == null || vehicle == null) {
            throw new IllegalArgumentException(
                    "Parking lot and vehicle cannot be null"
            );
        }

        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.canPark(vehicle)) {
                    return Optional.of(slot);
                }
            }
        }

        return Optional.empty();
    }
}
