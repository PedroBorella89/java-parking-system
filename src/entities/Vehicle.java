package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Vehicle {

    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private String model;
    private String plate;
    private final LocalDateTime entryTime;

    public Vehicle(String model, String plate) {
        this.model = model;
        this.plate = plate;
        this.entryTime = LocalDateTime.now().withNano(0);
    }

    public String getModel() {
        return model;
    }

    public String getPlate() {
        return plate;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return "Vehicle model: " + model
                + "\nPlate: " + plate
                + "\nEntry: " + DTF.format(entryTime);
    }
}
