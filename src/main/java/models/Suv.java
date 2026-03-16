package models;


public class Suv extends Vehicle{
    private String driveTrain;

    public Suv(String brand, String model, int yearOfManufacture, FuelType fuelType, String driveTrain) {
        super(brand, model, yearOfManufacture, fuelType);
        this.driveTrain = driveTrain;
    }

    public String getDriveTrain() {
        return driveTrain;
    }

    public void setDriveTrain(String driveTrain) {
        this.driveTrain = driveTrain;
    }

    @Override
    public String toString() {
        return "El " + super.getBrand() + " " + super.getModel() + " con tracción " + getDriveTrain()
                + ", es un SUV que no teme salir del asfalto. " +
                "Perfecto para aventuras al aire libre, terrenos dificiles " +
                "y escapadas de fin de semana con potencia y seguridad." + "\n";
    }
}
