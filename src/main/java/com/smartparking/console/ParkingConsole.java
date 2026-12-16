package com.smartparking.console;

import com.smartparking.model.ParkingFloor;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;
import com.smartparking.model.VehicleType;
import com.smartparking.service.ParkingService;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class ParkingConsole {

    private final ParkingService parkingService;
    private final Scanner scanner;

    public ParkingConsole(ParkingService parkingService) {
        this.parkingService = parkingService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        while (true) {

            displayMenu();

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {

                    case "1" -> parkVehicle();

                    case "2" -> removeVehicle();

                    case "3" -> showAvailability();

                    case "4" -> showFloorStatus();

                    case "5" -> showParkedVehicles();

                    case "6" -> searchVehicle();

                    case "7" -> {
                        System.out.println(
                                "Thank you for using Smart Parking!"
                        );
                        return;
                    }

                    default -> System.out.println(
                            "Invalid choice. Please try again."
                    );
                }

            } catch (IllegalArgumentException |
                     IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    private void displayMenu() {

        System.out.println("\n========================================");
        System.out.println("    SMART PARKING MANAGEMENT SYSTEM");
        System.out.println("========================================");

        // Display overall parking status
        System.out.println("Total Slots: "
                + parkingService.getTotalSlots());

        System.out.println("Available Slots: "
                + parkingService.getAvailableSlots());

        System.out.println("Occupied Slots: "
                + parkingService.getOccupiedSlots());

        // Display floor-wise parking status
        showFloorStatus();

        // Display menu options
        System.out.println("\n========== MENU ==========");

        System.out.println("1. Park Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. View Parking Availability");
        System.out.println("4. View Floor-wise Parking Status");
        System.out.println("5. View All Parked Vehicles");
        System.out.println("6. Search Vehicle");
        System.out.println("7. Exit");

        System.out.print("\nEnter your choice: ");
    }


    private void parkVehicle() {

        System.out.print("Enter vehicle number: ");
        String registrationNumber = scanner.nextLine();

        System.out.print("Enter vehicle type (CAR/BIKE): ");
        String typeInput = scanner.nextLine()
                .trim()
                .toUpperCase(Locale.ROOT);

        VehicleType type;

        try {
            type = VehicleType.valueOf(typeInput);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle type. Use CAR or BIKE.");
            return;
        }

        Vehicle vehicle = new Vehicle(registrationNumber, type);

        ParkingSlot slot = parkingService.parkVehicle(vehicle);

        System.out.println("\nVehicle parked successfully!");
        System.out.println("Vehicle Number: "
                + vehicle.getRegistrationNumber());
        System.out.println("Vehicle Type: " + vehicle.getType());
        System.out.println("Allocated Slot: " + slot.getSlotId());
        System.out.println("Available Slots: "
                + parkingService.getAvailableSlots());
    }

    private void removeVehicle() {

        System.out.print("Enter vehicle number: ");
        String registrationNumber = scanner.nextLine();

        ParkingSlot slot =
                parkingService.removeVehicle(registrationNumber);

        System.out.println("\nVehicle exited successfully!");
        System.out.println("Released Slot: " + slot.getSlotId());
        System.out.println("Available Slots: "
                + parkingService.getAvailableSlots());
    }

    private void showAvailability() {

        System.out.println("\n===== PARKING AVAILABILITY =====");

        System.out.println("Total Slots: "
                + parkingService.getTotalSlots());

        System.out.println("Available Slots: "
                + parkingService.getAvailableSlots());

        System.out.println("Occupied Slots: "
                + parkingService.getOccupiedSlots());

        System.out.println("Available Car Slots: "
                + parkingService.getAvailableSlotsByType(
                VehicleType.CAR));

        System.out.println("Available Bike Slots: "
                + parkingService.getAvailableSlotsByType(
                VehicleType.BIKE));
    }

    private void showFloorStatus() {

        System.out.println("\n===== FLOOR-WISE STATUS =====");

        System.out.printf(
                "%-15s %-10s %-12s %-10s%n",
                "Floor", "Total", "Available", "Occupied"
        );

        for (ParkingFloor floor :
                parkingService.getFloorDetails()) {

            System.out.printf(
                    "%-15s %-10d %-12d %-10d%n",
                    "Basement " + floor.getFloorNumber(),
                    floor.getTotalSlots(),
                    floor.getAvailableSlots(),
                    floor.getOccupiedSlots()
            );
        }
    }

    private void showParkedVehicles() {

        Map<String, ParkingSlot> vehicles =
                parkingService.getParkedVehicles();

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles are currently parked.");
            return;
        }

        System.out.println("\n===== PARKED VEHICLES =====");

        System.out.printf(
                "%-20s %-10s %-15s%n",
                "Vehicle Number", "Type", "Parking Slot"
        );

        for (Map.Entry<String, ParkingSlot> entry :
                vehicles.entrySet()) {

            ParkingSlot slot = entry.getValue();

            System.out.printf(
                    "%-20s %-10s %-15s%n",
                    entry.getKey(),
                    slot.getParkedVehicle().getType(),
                    slot.getSlotId()
            );
        }
    }

    private void searchVehicle() {

        System.out.print("Enter vehicle number: ");
        String registrationNumber = scanner.nextLine();

        Optional<ParkingSlot> result =
                parkingService.searchVehicle(registrationNumber);

        if (result.isPresent()) {

            ParkingSlot slot = result.get();

            System.out.println("\nVehicle found!");
            System.out.println("Vehicle Number: "
                    + slot.getParkedVehicle().getRegistrationNumber());
            System.out.println("Vehicle Type: "
                    + slot.getParkedVehicle().getType());
            System.out.println("Parking Slot: " + slot.getSlotId());

        } else {
            System.out.println("Vehicle not found.");
        }
    }
}
