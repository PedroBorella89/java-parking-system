package entities;

import exceptions.DomainException;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private static final Double HOURLY_RATE = 5.0;

    private List<Vehicle> vehicles = new ArrayList<Vehicle>();

    public void addVehicle(Vehicle vehicle) {
        for (Vehicle v : vehicles) {
            if (vehicle.getPlate().equals(v.getPlate())) {
                throw new DomainException("Vehicle plate already exists!");
            }
        }

        vehicles.add(vehicle);
    }

    public List<Vehicle> listVehicles() {
        return List.copyOf(vehicles);
    }

    public Vehicle findVehicleByPlate(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlate().equals(plate)) {
                return v;
            }
        }

        throw new DomainException("Vehicle plate not found!");
    }

    public Duration calculateParkingDuration(Vehicle vehicle, LocalDateTime exitTime) {
        if (exitTime.isBefore(vehicle.getEntryTime())) {
            throw new DomainException("Exit time cannot be before entry time!");
        }
        
        return Duration.between(vehicle.getEntryTime(), exitTime);
    }

    public double calculateParkingFee(Duration duration) {
        double totalHours = duration.toSeconds() / 3600.0;
        double billableHours = Math.ceil(totalHours);

        if (billableHours < 1) {
            billableHours = 1;
        }

        return billableHours *  HOURLY_RATE;
    }
}
