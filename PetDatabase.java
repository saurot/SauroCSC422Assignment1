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

import java.util.ArrayList;
import java.util.Scanner;

public class PetDatabase {
    private ArrayList<Pet> pets = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> showPets();
                case 2 -> addPets();
                case 3 -> updatePet();
                case 4 -> removePet();
                case 5 -> searchByName();
                case 6 -> searchByAge();
                case 7 -> { 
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

    private void addPets() {
        int count = 0;
        while (true) {
            System.out.print("add pet (name, age): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) break;
            String[] parts = input.split(" ");
            if (parts.length == 2) {
                pets.add(new Pet(parts[0], Integer.parseInt(parts[1])));
                count++;
            }
        }
        System.out.println(count + " pets added.");
    }

    private void showPets() {
        printTable(pets);
    }

    private void updatePet() {
        showPets();
        System.out.print("Enter the pet ID you want to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (id >= 0 && id < pets.size()) {
            System.out.print("Enter new name and new age: ");
            String[] parts = scanner.nextLine().split(" ");
            Pet oldPet = pets.get(id);
            String oldName = oldPet.getName();
            int oldAge = oldPet.getAge();
            oldPet.setName(parts[0]);
            oldPet.setAge(Integer.parseInt(parts[1]));
            System.out.printf("%s %d changed to %s %d.%n", oldName, oldAge, oldPet.getName(), oldPet.getAge());
        } else {
            System.out.println("Invalid ID.");
        }
    }

    private void removePet() {
        showPets();
        System.out.print("Enter the pet ID to remove: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (id >= 0 && id < pets.size()) {
            Pet removed = pets.remove(id);
            System.out.printf("%s %d is removed.%n", removed.getName(), removed.getAge());
        } else {
            System.out.println("Invalid ID.");
        }
    }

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

    private void searchByAge() {
        System.out.print("Enter age to search: ");
        int age = Integer.parseInt(scanner.nextLine());
        ArrayList<Pet> results = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getAge() == age) results.add(pet);
        }
        printTable(results);
    }

    private void printTable(ArrayList<Pet> list) {
        System.out.println("+----------------------+");
        System.out.println("| ID | NAME      | AGE |");
        System.out.println("+----------------------+");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("| %2d | %-10s | %3d |%n", i, list.get(i).getName(), list.get(i).getAge());
        }
        System.out.println("+----------------------+");
        System.out.println(list.size() + " rows in set.");
    }

    public static void main(String[] args) {
        new PetDatabase().run();
    }
}