package entities;

public class Vehicle {

    private String model;
    private String plate;

    public Vehicle(String model, String plate) {
        this.model = model;
        this.plate = plate;
    }

    public String getModel() {
        return model;
    }

    public String getPlate() {
        return plate;
    }

    @Override
    public String toString() {
        return "Vehicle model: " + model + " || Plate: " + plate;
    }
}
