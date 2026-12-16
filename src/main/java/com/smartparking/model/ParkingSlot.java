

package com.smartparking.model;

public class ParkingSlot {

    private final String slotId;
    private final VehicleType supportedType;
    private Vehicle parkedVehicle;

    public ParkingSlot(String slotId, VehicleType supportedType) {

        if (slotId == null || slotId.isBlank()) {
            throw new IllegalArgumentException(
                    "Slot ID cannot be empty"
            );
        }

        if (supportedType == null) {
            throw new IllegalArgumentException(
                    "Supported type cannot be null"
            );
        }

        this.slotId = slotId.trim().toUpperCase();
        this.supportedType = supportedType;
        this.parkedVehicle = null;
    }

    public String getSlotId() {
        return slotId;
    }

    public VehicleType getSupportedType() {
        return supportedType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public boolean canPark(Vehicle vehicle) {
        return vehicle != null
                && isAvailable()
                && supportedType == vehicle.getType();
    }

    public void park(Vehicle vehicle) {

        if (!canPark(vehicle)) {
            throw new IllegalStateException(
                    "Slot is occupied or incompatible"
            );
        }

        this.parkedVehicle = vehicle;
    }

    public void vacate() {

        if (isAvailable()) {
            throw new IllegalStateException(
                    "Slot is already empty"
            );
        }

        this.parkedVehicle = null;
    }
}

