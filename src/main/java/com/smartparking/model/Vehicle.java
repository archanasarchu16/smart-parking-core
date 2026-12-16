
package com.smartparking.model;
import com.smartparking.model.VehicleType;
public class Vehicle {

    private final String registrationNumber;
    private final VehicleType type;

    public Vehicle(String registrationNumber, VehicleType type) {

        if (registrationNumber == null ||
                registrationNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Registration number cannot be empty"
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Vehicle type cannot be null"
            );
        }

        this.registrationNumber =
                registrationNumber.trim().toUpperCase();

        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }
}
