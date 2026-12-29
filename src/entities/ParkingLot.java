package entities;

import exceptions.DomainException;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private static final double BASIC_HOURLY_RATE = 10.0;
    private static final double EXTRA_HOURLY_RATE = 5.0;

    private double totalRevenue = 0.0;
    private List<Vehicle> vehicles = new ArrayList<>();

    public double getTotalRevenue() {
        return totalRevenue;
    }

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
        double totalHours = duration.toMinutes() / 60.0;
        double billableHours = Math.ceil(totalHours);

        if (billableHours < 1) {
            billableHours = 1;
        }

        return (billableHours - 1.0) * EXTRA_HOURLY_RATE + BASIC_HOURLY_RATE;
    }

    public void completeCheckout(Vehicle vehicle, double parkingFee) {
        boolean removed = vehicles.remove(vehicle);

        if (!removed) {
            throw new DomainException("Vehicle is no longer parked!");
        }

        totalRevenue += parkingFee;
    }
}
