package models;



public class Sport extends Vehicle{
    private String topSpeed;

    public Sport(String brand, String model, int yearOfManufacture, FuelType fuelType, String topSpeed) {
        super(brand, model, yearOfManufacture, fuelType);
        this.topSpeed = topSpeed;
    }

    public String getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(String topSpeed) {
        this.topSpeed = topSpeed;
    }

    @Override
    public String toString() {
        return "Diseñado para quienes viven la carretera intensamente: el " + super.getBrand() + " "
                + super.getModel() + " alcanza una velocidad máxima de " + getTopSpeed() +
                ", combinando elegancia y rendimiento en cada curva." + "\n";
    }
}
