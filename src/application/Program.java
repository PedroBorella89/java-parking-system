package application;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.ParkingLot;
import entities.Vehicle;
import exceptions.DomainException;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
                .withResolverStyle(ResolverStyle.STRICT);

        ParkingLot parkingLot = new ParkingLot();

        int option;

        do {
            showMenu();
            option = readOption(sc);

            switch (option) {
                case 1:
                    registerVehicle(sc, parkingLot);
                    break;

                case 2:
                    listVehicles(parkingLot);
                    break;

                case 3:
                    checkoutVehicle(sc, parkingLot, dtf);
                    break;

                case 4:
                    showTotalRevenue(parkingLot);
                    break;

                case 0:
                    System.out.println("Program finished!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        } while (option != 0);

        sc.close();
    }
    
    private static void showMenu() {
        System.out.println();
        System.out.println("===== PARKING SYSTEM =====");
        System.out.println();
        System.out.println("1 - Register vehicle");
        System.out.println("2 - List parked vehicles");
        System.out.println("3 - Vehicle checkout");
        System.out.println("4 - Show total revenue");
        System.out.println("0 - Exit");
        System.out.println();
    }
    
    private static void registerVehicle(Scanner sc, ParkingLot parkingLot) {
        System.out.println("===== REGISTER VEHICLE =====");
        System.out.println();
        System.out.print("Enter model: ");
        String model = sc.nextLine();
        System.out.print("Enter plate: ");
        String plate = sc.nextLine();
        Vehicle vehicle = new Vehicle(model, plate);

        try {
            parkingLot.addVehicle(vehicle);
            System.out.println("Vehicle registered!");
        } catch (DomainException ex) {
            System.out.println(ex.getMessage());
            System.out.println();
        }
    }
    
    private static void listVehicles(ParkingLot parkingLot) {
        System.out.println("===== PARKED VEHICLES =====");
        System.out.println();

        List<Vehicle> parkedVehicles = parkingLot.listVehicles();

        if (parkedVehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
        } else {
            for (Vehicle v : parkedVehicles) {
                System.out.println(v);
                System.out.println();
            }
        }
    }

    private static void checkoutVehicle(Scanner sc, ParkingLot parkingLot, DateTimeFormatter dtf) {
        System.out.println("===== CHECKOUT VEHICLE =====");
        System.out.println();
        System.out.print("Enter the vehicle's plate: ");
        String searchPlate = sc.nextLine();

        try {
            Vehicle foundVehicle = parkingLot.findVehicleByPlate(searchPlate);
            System.out.println(foundVehicle);
            System.out.println();
            System.out.println("Enter exit date and time (dd/MM/yyyy HH:mm): ");
            LocalDateTime exitTime = LocalDateTime.parse(sc.nextLine(), dtf);

            Duration duration = parkingLot.calculateParkingDuration(foundVehicle, exitTime);
            double parkingFee = parkingLot.calculateParkingFee(duration);

            System.out.println();
            System.out.printf("Parking duration: %02dh %02dm%n",
                    duration.toHours(),
                    duration.toMinutesPart());
            System.out.printf("Parking fee: $%.2f%n", parkingFee);
            System.out.println();

            System.out.print("Confirm payment (Y/N): ");
            String paymentConfirmation = sc.nextLine();
            System.out.println();

            if (paymentConfirmation.equalsIgnoreCase("Y")) {
                parkingLot.completeCheckout(foundVehicle, parkingFee);
                System.out.println("Payment confirmed successfully!");
            } else if (paymentConfirmation.equalsIgnoreCase("N")) {
                System.out.println("Payment cancelled!");
            } else {
                System.out.println("Invalid input! Enter Y or N.");
            }
        } catch (DomainException ex) {
            System.out.println(ex.getMessage());
            System.out.println();
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date or time! Enter a valid date and time.");
            System.out.println();
        }
    }

    private static void showTotalRevenue(ParkingLot parkingLot) {
        System.out.println("===== TOTAL REVENUE =====");
        System.out.println();
        System.out.printf("Total revenue: $%.2f%n", parkingLot.getTotalRevenue());
    }

    private static int readOption(Scanner sc) {
        System.out.print("Choose an option: ");

        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please try again.");
            sc.nextLine();
            System.out.print("Choose an option: ");
        }

        int option = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return option;
    }
}
