/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package customer.database;
import java.util.ArrayList;

class Customer {
    int id;
    String name;
    String email;

    // Constructor
    Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Display customer details
    void displayCustomer() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }
}

public class CustomerDatabase {

 public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();

        // Add customers
        customers.add(new Customer(1, "Sharon Mukore", "sharon@gmail.com"));
        customers.add(new Customer(2, "Takemore Ncube", "takemore@gmail.com"));
        customers.add(new Customer(3, "Annie Nhekede", "anne@gmail.com"));
        customers.add(new Customer(4, "Edwin Rukasha", "edwin@gmail.com"));

        // Display customers
        for (Customer c : customers) {
            c.displayCustomer();
        }
    }
}
    
    

