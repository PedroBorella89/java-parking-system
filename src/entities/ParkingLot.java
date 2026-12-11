package entities;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private List<Vehicle> vehicles = new ArrayList<Vehicle>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public List<Vehicle> listVehicles() {
        return List.copyOf(vehicles);
    }

}
