/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package credit.customers;
import java.util.ArrayList;

class Customer {
    int id;
    String name;
    String email;
    int accountnumber;
    String bankname;

    // Constructor
    Customer(int id, String name, String email,int accountnumber,String bankname) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.accountnumber = accountnumber;
        this.bankname = bankname;
    }

    // Display customer details
    void displayCustomer() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Accountnumber: " + accountnumber);
        System.out.println("Bankname: " + bankname);
        System.out.println("----------------------");
    }
}

public class CreditCustomers {

 public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();

        // Add customers
        customers.add(new Customer(1, "Sharon Mukore", "sharon@gmail.com",12345,"CBZ"));
        customers.add(new Customer(2, "Takemore Ncube", "takemore@gmail.com",56789, "ZB"));
        customers.add(new Customer(3, "Annie Nhekede", "anne@gmail.com",112233, "POSB"));
        customers.add(new Customer(4, "Edwin Rukasha", "edwin@gmail.com",445566,"FBC"));
        customers.add(new Customer(5, "Munyaradzi Zhou", "munyaradzi@gmail.com",778899,"BancABC"));

        // Display customers
        for (Customer c : customers) {
            c.displayCustomer();
        }
    }
}
    
    

