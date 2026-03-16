package models;

public class Sedan extends Vehicle {
    private int bootCapacity;

    public Sedan(String brand, String model, int yearOfManufacture, FuelType fuelType, int bootCapacity) {
        super(brand, model, yearOfManufacture, fuelType);
        this.bootCapacity = bootCapacity;
    }

    public int getBootCapacity() {
        return bootCapacity;
    }

    public void setBootCapacity(int bootCapacity) {
        this.bootCapacity = bootCapacity;
    }

    @Override
    public String toString() {
        return "Con su espacioso maletero de " + getBootCapacity() +
                " litros y un diseño pensado para el confort, el " + super.getBrand() + " "
                + super.getModel() + " es el compañero idedal para viajes familiares y " +
                "trayectos diarios con estilo." + "\n";
    }
}
