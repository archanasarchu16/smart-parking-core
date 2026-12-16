
package com.smartparking;

import com.smartparking.console.ParkingConsole;
import com.smartparking.model.ParkingLot;
import com.smartparking.service.ParkingService;
import com.smartparking.strategy.FirstAvailableStrategy;
import com.smartparking.strategy.SlotAllocationStrategy;

public class Main {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot(4);

        SlotAllocationStrategy strategy =
                new FirstAvailableStrategy();

        ParkingService parkingService =
                new ParkingService(parkingLot, strategy);

        ParkingConsole console =
                new ParkingConsole(parkingService);

        console.start();
    }
}