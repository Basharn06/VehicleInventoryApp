package com.pluralsight;

import java.util.Scanner;

public class VehicleInventoryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Vehicle[] inventory = new Vehicle[20];
        int vehicleCount = 6;

        // Preload vehicles
        inventory[0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500);
        inventory[1] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000);
        inventory[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        inventory[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        inventory[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        inventory[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);

        // Menu loop
        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1 - List all vehicles");
            System.out.println("2 - Search by make/model");
            System.out.println("5 - Add a vehicle");
            System.out.println("6 - Quit");
            System.out.print("Enter your command: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    listAllVehicles(inventory, vehicleCount);
                    break;
                case 2:
                    searchByMakeModel(scanner, inventory, vehicleCount);
                    break;
                case 5:
                    vehicleCount = addVehicle(scanner, inventory, vehicleCount);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    public static void listAllVehicles(Vehicle[] inventory, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(inventory[i]);
        }
    }

    public static void searchByMakeModel(Scanner scanner, Vehicle[] inventory, int count) {
        System.out.print("Enter make or model: ");
        String search = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (inventory[i].getMakeModel().toLowerCase().contains(search)) {
                System.out.println(inventory[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No matches found.");
    }

    public static int addVehicle(Scanner scanner, Vehicle[] inventory, int count) {
        if (count >= inventory.length) {
            System.out.println("Inventory is full!");
            return count;
        }

        System.out.print("Enter vehicle ID: ");
        long id = scanner.nextLong();
        scanner.nextLine();
        System.out.print("Enter make/model: ");
        String model = scanner.nextLine();
        System.out.print("Enter color: ");
        String color = scanner.nextLine();
        System.out.print("Enter odometer reading: ");
        int odo = scanner.nextInt();
        System.out.print("Enter price: ");
        float price = scanner.nextFloat();

        inventory[count] = new Vehicle(id, model, color, odo, price);
        System.out.println("Vehicle added!");
        return count + 1;
    }
}
