/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cash.customers;

import java.util.ArrayList;

class Customer {

    int id;
    String name;

    // Constructor
    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Method to display customer details
    public void displayCustomer() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("----------------------");
    }
}

public class CashCustomers {

    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();

        // Add customers
        customers.add(new Customer(1, "Sharon Mukore"));
        customers.add(new Customer(2, "Takemore Ncube"));
        customers.add(new Customer(3, "Annie Nhekede"));
        customers.add(new Customer(4, "Edwin Rukasha"));

        // Display customers
        for (Customer c : customers) {
            c.displayCustomer();
        }
    }
}