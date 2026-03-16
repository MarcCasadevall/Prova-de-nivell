package app;

import models.Sedan;
import models.Sport;
import models.Vehicle;
import utils.Service;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicleA = new Sedan("Toyota","Corola",1990,"Gasoil",20);
        Vehicle vehicleB = new Sport("Seat", "Leon",2020,"benzine","240KM");

        System.out.println(vehicleA.toString());
        System.out.println(vehicleB.toString());
        Service.getVehicleArrayList();
    }
}
