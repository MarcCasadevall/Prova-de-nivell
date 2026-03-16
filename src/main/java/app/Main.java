package app;

import models.FuelType;
import models.Sedan;
import models.Sport;
import models.Vehicle;
import utils.Service;


public class Main {
    public static void main(String[] args) {
        Service service = new Service();

        Vehicle vehicleA = new Sedan("Toyota","Corola",1990, FuelType.DIESEL,20);
        Vehicle vehicleB = new Sport("Seat", "Leon",2020,FuelType.GASOLINE,"240KM");

        service.addVehicle(vehicleA);
        service.addVehicle(vehicleB);

        System.out.println(vehicleA.toString());
        System.out.println(vehicleB.toString());

        service.printVehiclesList();
        service.filterVehiclesByYear(2000);
        service.filterVehiclesByTypeAndFuel(Sedan.class,FuelType.DIESEL);
    }
}
