package clinic;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Pet> pets = new ArrayList<>();
    private static ArrayList<Owner> owners = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        pets.add(new Dog(1, "Buddy", 3, false, "Labrador"));
        pets.add(new Cat(2, "Kitty", 2, false, "Siamese"));

        owners.add(new Owner(1, "Ernazar", "87001234567", "Almaty", 2));

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: addPet(); break;
                case 2: viewPets(); break;
                case 3: addOwner(); break;
                case 4: viewOwners(); break;
                case 5: demonstratePolymorphism(); break; // жаңа меню пункт
                case 0:
                    System.out.println("Goodbye");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== VET CLINIC SYSTEM ===");
        System.out.println("1. Add Pet");
        System.out.println("2. View All Pets");
        System.out.println("3. Add Owner");
        System.out.println("4. View All Owners");
        System.out.println("5. Demonstrate Polymorphism");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addPet() {
        System.out.print("Pet type (Dog/Cat): ");
        String type = scanner.nextLine();

        System.out.print("Pet ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Vaccinated (true/false): ");
        boolean vaccinated = scanner.nextBoolean();
        scanner.nextLine();

        if (type.equalsIgnoreCase("Dog")) {
            System.out.print("Breed: ");
            String breed = scanner.nextLine();
            pets.add(new Dog(id, name, age, vaccinated, breed));
        } else if (type.equalsIgnoreCase("Cat")) {
            System.out.print("Color: ");
            String color = scanner.nextLine();
            pets.add(new Cat(id, name, age, vaccinated, color));
        } else {
            pets.add(new Pet(id, name, type, age, vaccinated));
        }
        System.out.println("Pet added successfully");
    }

    private static void viewPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets found.");
            return;
        }
        for (Pet pet : pets) {
            System.out.println(pet);
        }
    }

    private static void addOwner() {
        System.out.print("Owner ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Visit count: ");
        int visits = scanner.nextInt();
        scanner.nextLine();
        owners.add(new Owner(id, name, phone, address, visits));
        System.out.println("Owner added successfully");
    }

    private static void viewOwners() {
        if (owners.isEmpty()) {
            System.out.println("No owners found.");
            return;
        }
        for (Owner owner : owners) {
            System.out.println(owner);
        }
    }
    // Show Polymorphism
    private static void demonstratePolymorphism() {
        System.out.println("\n=== Demonstrating Polymorphism ===");
        for (Pet pet : pets) {
            System.out.print(pet.getName() + " says: ");
            pet.makeSound();
        }
    }
}

