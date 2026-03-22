/**
 * Java program to demonstrate Factory pattern with instantiation and object.
 */

package com.mypatterns;

import java.util.Objects;

// Main class.
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating instances of an Customer with help of Factory class.
        Customer newCustomer = new Factory().createCustomer(1, "Stive");
        Customer newCustomer1 = new Factory().createCustomer(2, "John");
        Customer newCustomer2 = new Factory().createCustomer(3, "Barbara");
        Customer newCustomer3 = new Factory().createCustomer(4, "Jenifer");

        // Printing information about customers to console.
        System.out.println("Customer 1: " + newCustomer.toString());
        System.out.println("Customer 2: " + newCustomer1.toString());
        System.out.println("Customer 3: " + newCustomer2.toString());
        System.out.println("Customer 4: " + newCustomer3.toString());
    }
}

// Class Customer.
class Customer {

    // Fields of a class.
    int id;
    String name;

    // Default constructor of the class.
    public Customer() {

    }

    // Constructor of the class.
    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters of the class.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Setters of the class.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return id == customer.id && Objects.equals(name, customer.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "id = " + id +
                ", name = " + name;
    }
}

// Class Controller.
class Factory {

    // Method to create an instance of Customer.
    public Customer createCustomer (int id, String name) {

        // Creating new Customer.
        Customer customer = new Customer(id, name);

        // Return statement.
        return customer;

    }
}