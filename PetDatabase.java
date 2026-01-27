/*
 * Name: Thomas Sauro
 * Course: CSC 422
 * Assignment: Assignment 1, Part 2
 * Date: 1/18/26
 *
 * File: PetDatabase.java
 * Description:
 * Provides the main program for managing pets in memory.
 * Release 1: Supports adding pets and viewing all pets in a table.
 * Later releases will add search, update, and remove functionality.
 */

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PetDatabase {
    private ArrayList<Pet> pets = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final int MAX_PETS = 5;              // Database size limit.
    private static final String FILE_NAME = "pets.txt"; // File for saving/loading pets.

    public void run() {
        loadPets(); // Load pets from file at startup.

        while (true) {
            printMenu();
            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                continue;
            }

            switch (choice) {
                case 1 -> showPets();
                case 2 -> addPets();
                case 3 -> updatePet();
                case 4 -> removePet();
                case 5 -> searchByName();
                case 6 -> searchByAge();
                case 7 -> {
                    savePets();             // Save pets to file on exit.
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void printMenu() {
        System.out.println("Pet Database Program.");
        System.out.println("What would you like to do?");
        System.out.println("1) View all pets");
        System.out.println("2) Add more pets");
        System.out.println("3) Update an existing pet");
        System.out.println("4) Remove an existing pet");
        System.out.println("5) Search pets by name");
        System.out.println("6) Search pets by age");
        System.out.println("7) Exit program");
        System.out.print("Your choice: ");
    }

    // Add pets with validation for format, age, and database size.
    private void addPets() {
        int count = 0;
        while (true) {
            if (pets.size() >= MAX_PETS) {
                System.out.println("Error: Database is full.");
                break;
            }
            System.out.print("add pet (name, age): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) break;

            String[] parts = input.split(" ");
            if (parts.length != 2) {
                System.out.println("Error: " + input + " is not a valid input.");
                continue;
            }

            String name = parts[0];
            int age;
            try {
                age = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Error: " + parts[1] + " is not a valid age.");
                continue;
            }

            if (age < 1 || age > 20) {
                System.out.println("Error: " + age + " is not a valid age.");
                continue;
            }

            pets.add(new Pet(name, age));
            count++;
        }
        System.out.println(count + " pets added.");
    }

    // Display all pets in a formatted table.
    private void showPets() {
        printTable(pets);
    }

    // Update an existing pet with validation for ID, format, and age.
    private void updatePet() {
        showPets();
        System.out.print("Enter the pet ID you want to update: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (id >= 0 && id < pets.size()) {
                System.out.print("Enter new name and new age: ");
                String[] parts = scanner.nextLine().split(" ");
                if (parts.length != 2) {
                    System.out.println("Error: Invalid input format.");
                    return;
                }
                String newName = parts[0];
                int newAge;
                try {
                    newAge = Integer.parseInt(parts[1]);
                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid age format.");
                    return;
                }
                if (newAge < 1 || newAge > 20) {
                    System.out.println("Error: " + newAge + " is not a valid age.");
                    return;
                }
                Pet oldPet = pets.get(id);
                System.out.printf("%s %d changed to %s %d.%n",
                        oldPet.getName(), oldPet.getAge(), newName, newAge);
                oldPet.setName(newName);
                oldPet.setAge(newAge);
            } else {
                System.out.println("Error: ID " + id + " does not exist.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format.");
        }
    }

    // Remove a pet with ID validation.
    private void removePet() {
        showPets();
        System.out.print("Enter the pet ID to remove: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (id >= 0 && id < pets.size()) {
                Pet removed = pets.remove(id);
                System.out.printf("%s %d is removed.%n", removed.getName(), removed.getAge());
            } else {
                System.out.println("Error: ID " + id + " does not exist.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format.");
        }
    }

    // Search pets by name.
    private void searchByName() {
        System.out.print("Enter a name to search: ");
        String name = scanner.nextLine().toLowerCase();
        ArrayList<Pet> results = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getName().toLowerCase().equals(name)) {
                results.add(pet);
            }
        }
        printTable(results);
    }

    // Search pets by age.
    private void searchByAge() {
        System.out.print("Enter age to search: ");
        try {
            int age = Integer.parseInt(scanner.nextLine());
            ArrayList<Pet> results = new ArrayList<>();
            for (Pet pet : pets) {
                if (pet.getAge() == age) results.add(pet);
            }
            printTable(results);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid age format.");
        }
    }

    // Print pets in a formatted table.
    private void printTable(ArrayList<Pet> list) {
        System.out.println("+----------------------+");
        System.out.println("| ID | NAME      | AGE |");
        System.out.println("+----------------------+");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("| %2d | %-10s | %3d |%n",
                    i, list.get(i).getName(), list.get(i).getAge());
        }
        System.out.println("+----------------------+");
        System.out.println(list.size() + " rows in set.");
    }

    // Load pets from pets.txt at startup.
    private void loadPets() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No pets file found. Starting with empty database.");
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(" ");
                if (parts.length == 2) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    pets.add(new Pet(name, age));
                }
            }
            System.out.println(pets.size() + " pets loaded.");
        } catch (Exception e) {
            System.out.println("Error loading pets file.");
        }
    }

    // Save pets to pets.txt on exit.
    private void savePets() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Pet pet : pets) {
                writer.println(pet.getName() + " " + pet.getAge());
            }
            System.out.println("Saving pets to " + FILE_NAME + "...");
        } catch (IOException e) {
            System.out.println("Error saving pets.");
        }
    }

    public static void main(String[] args) {
        new PetDatabase().run();
    }
}