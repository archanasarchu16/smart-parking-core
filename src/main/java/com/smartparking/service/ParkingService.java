package com.smartparking.service;

import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;
import com.smartparking.strategy.SlotAllocationStrategy;
import com.smartparking.model.ParkingFloor;
import java.util.List;
import java.util.Locale;
import com.smartparking.model.VehicleType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ParkingService {

    private final ParkingLot parkingLot;
    private final SlotAllocationStrategy allocationStrategy;
    private final Map<String, ParkingSlot> parkedVehicles;

    public ParkingService(
            ParkingLot parkingLot,
            SlotAllocationStrategy allocationStrategy) {

        if (parkingLot == null || allocationStrategy == null) {
            throw new IllegalArgumentException(
                    "Parking lot and strategy cannot be null"
            );
        }

        this.parkingLot = parkingLot;
        this.allocationStrategy = allocationStrategy;
        this.parkedVehicles = new HashMap<>();
    }

    public ParkingSlot parkVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle cannot be null"
            );
        }

        String registrationNumber =
                vehicle.getRegistrationNumber();

        if (parkedVehicles.containsKey(registrationNumber)) {
            throw new IllegalStateException(
                    "Vehicle is already parked"
            );
        }

        Optional<ParkingSlot> availableSlot =
                allocationStrategy.findSlot(parkingLot, vehicle);

        if (availableSlot.isEmpty()) {
            throw new IllegalStateException(
                    "No compatible parking slot available"
            );
        }

        ParkingSlot slot = availableSlot.get();

        slot.park(vehicle);

        parkedVehicles.put(registrationNumber, slot);

        return slot;
    }

    public ParkingSlot removeVehicle(String registrationNumber) {

        if (registrationNumber == null ||
                registrationNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Registration number cannot be empty"
            );
        }

        registrationNumber =
                registrationNumber.trim().toUpperCase();

        ParkingSlot slot = parkedVehicles.get(registrationNumber);

        if (slot == null) {
            throw new IllegalStateException(
                    "Vehicle is not parked"
            );
        }

        slot.vacate();

        parkedVehicles.remove(registrationNumber);

        return slot;
    }

    public long getAvailableSlots() {
        return parkingLot.getAvailableSlots();
    }

    public long getOccupiedSlots() {
        return parkingLot.getOccupiedSlots();
    }
    public Optional<ParkingSlot> searchVehicle(
            String registrationNumber) {

        if (registrationNumber == null ||
                registrationNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Registration number cannot be empty"
            );
        }

        registrationNumber =
                registrationNumber.trim().toUpperCase();

        return Optional.ofNullable(
                parkedVehicles.get(registrationNumber)
        );
    }
    public int getTotalSlots() {
        return parkingLot.getTotalSlots();
    }
    public List<ParkingFloor> getFloorDetails() {
        return parkingLot.getFloors();
    }
    public Map<String, ParkingSlot> getParkedVehicles() {
        return Map.copyOf(parkedVehicles);
    }
    public long getAvailableSlotsByType(VehicleType type) {

        long count = 0;

        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.isAvailable()
                        && slot.getSupportedType() == type) {
                    count++;
                }
            }
        }

        return count;
    }
}