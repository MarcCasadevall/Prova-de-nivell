package utils;

import models.FuelType;
import models.Vehicle;

import java.util.ArrayList;

public class Service {
    private static ArrayList<Vehicle> vehicleArrayList = new ArrayList<>();


    public static ArrayList<Vehicle> getVehicleArrayList() {
        return vehicleArrayList;
    }

    public static void setVehicleArrayList(ArrayList<Vehicle> vehicleArrayList) {
        Service.vehicleArrayList = vehicleArrayList;
    }


    public void addVehicle(Vehicle vehicle) {
        vehicleArrayList.add(vehicle);
    }

    public void printVehiclesList() {
        vehicleArrayList.forEach(vehicle -> System.out.println(
                vehicle.getBrand() + " " +
                        vehicle.getModel() + " " +
                        vehicle.getYearOfManufacture() + " " +
                        vehicle.getFuelType() + "\n"));
    }

    public void filterVehiclesByYear(int year) {
        vehicleArrayList.forEach(vehicle -> {
            if (vehicle.getYearOfManufacture() >= year) {
                System.out.println(
                        vehicle.getBrand() + " " +
                                vehicle.getModel() + " " +
                                vehicle.getYearOfManufacture() + " " +
                                vehicle.getFuelType() + "\n"
                );
            }
        });
    }

    public void filterVehiclesByTypeAndFuel(Class<?> vehicleType, FuelType fuelType) {

        vehicleArrayList.forEach(vehicle -> {

            if (vehicleType.isInstance(vehicle) && vehicle.getFuelType() == fuelType) {

                System.out.println(
                        vehicle.getBrand() + " " +
                                vehicle.getModel() + " " +
                                vehicle.getYearOfManufacture()
                );

            }

        });
    }
}
