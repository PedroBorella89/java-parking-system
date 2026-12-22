package application;

import entities.ParkingLot;
import entities.Vehicle;
import exceptions.DomainException;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ParkingLot parkingLot = new ParkingLot();

        int option;

        do {
            System.out.println();
            System.out.println("===== PARKING SYSTEM =====");
            System.out.println();
            System.out.println("1 - Register vehicle");
            System.out.println("2 - List parked vehicles");
            System.out.println("0 - Exit");
            System.out.println();
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (option) {
                case 1:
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
                    break;

                case 2:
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
}
