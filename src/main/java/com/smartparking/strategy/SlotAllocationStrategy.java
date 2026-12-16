
package com.smartparking.strategy;

import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;

import java.util.Optional;

public interface SlotAllocationStrategy {

    Optional<ParkingSlot> findSlot(
            ParkingLot parkingLot,
            Vehicle vehicle
    );
}
