/*
 * Name: Thomas Sauro
 * Course: CSC 422
 * Assignment: Assignment 1, Part 2
 * Date: 1/16/26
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
                case 3 -> { 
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
        System.out.println("3) Exit program");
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
        System.out.println("+----------------------+");
        System.out.println("| ID | NAME      | AGE |");
        System.out.println("+----------------------+");
        for (int i = 0; i < pets.size(); i++) {
            System.out.printf("| %2d | %-10s | %3d |%n", i, pets.get(i).getName(), pets.get(i).getAge());
        }
        System.out.println("+----------------------+");
        System.out.println(pets.size() + " rows in set.");
    }

    public static void main(String[] args) {
        new PetDatabase().run();
    }
}