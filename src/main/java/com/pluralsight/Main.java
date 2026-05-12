package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();

        House house1 = new House("AirBnb", "2020-05-15", 850000, "123 Marsh Ln", 1, 4000,7000);
        House house2  = new House("Vacation home", "2025-08-05",600000,"123 Hotel Ave",2,4000,3000);

        Vehicle vehicle1 = new Vehicle("Tom's truck", "2019-03-20", 40000, "Ford F-150", 2019, 120000);
        Vehicle vehicle2 = new Vehicle("My car", "2021-07-12", 30000, "Toyota Camry", 2021, 110000);
        assets.add(house1);
        assets.add(house2);
        assets.add(vehicle1);
        assets.add(vehicle2);

        for (Asset asset: assets){
            System.out.println("\nDescription: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: $" + asset.getOriginalCost());
            System.out.println("Current Value: $" + asset.getValue());

            if (asset instanceof House house) {

                System.out.println("Address: " + house.getAddress());

            } else if (asset instanceof Vehicle vehicle) {

                System.out.println("Vehicle: " +
                        vehicle.getYear() + " " +
                        vehicle.getMakeModel());
            }

        }

    }
}
