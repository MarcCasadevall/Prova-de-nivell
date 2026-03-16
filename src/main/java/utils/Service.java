package utils;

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

    public void getVehiclesList() {
        vehicleArrayList.forEach(vehicle -> System.out.println(vehicle.toString()));
    }
}
