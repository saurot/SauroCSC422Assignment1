/*
 * Name: Thomas Sauro
 * Course: CSC 422
 * Assignment: Assignment 1, Part 2
 * Date: 1/16/26
 *
 * File: Pet.java
 * Description:
 * Defines the Pet class with fields for name and age,
 * along with getters, setters, and a formatted string output.
 */

public class Pet {
    private String name;
    private int age;

    // Constructor
    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() { 
        return name; 
    }

    public int getAge() { 
        return age; 
    }

    // Setters
    public void setName(String name) { 
        this.name = name; 
    }

    public void setAge(int age) { 
        this.age = age; 
    }

    // String representation for formatted output
    @Override
    public String toString() {
        return String.format("%-10s %4d", name, age);
    }
}