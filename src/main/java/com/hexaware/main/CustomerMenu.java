
package com.hexaware.main;

import com.hexaware.model.Customer;
import com.hexaware.service.impl.CustomerServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class CustomerMenu {

    private static final CustomerServiceImpl customerService =
            new CustomerServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ CUSTOMER MANAGEMENT ------");
            System.out.println("1. Add Customer");
            System.out.println("2. Search Customer by ID");
            System.out.println("3. View All Customers");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1:
                        addCustomer(scanner);
                        break;

                    case 2:
                        searchCustomer(scanner);
                        break;

                    case 3:
                        viewAllCustomers();
                        break;

                    case 0:
                        System.out.println("Returning to Main Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void addCustomer(Scanner scanner)
            throws SQLException {

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer(
                0, name, email, phone, address
        );

        customerService.addCustomer(customer);
    }

    private static void searchCustomer(Scanner scanner)
            throws SQLException {

        System.out.print("Enter customer ID: ");
        int id = scanner.nextInt();

        Customer customer = customerService.getCustomerById(id);

        if (customer != null) {
            System.out.println("Customer ID: " + customer.getCustomerId());
            System.out.println("Name: " + customer.getCustomerName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Phone: " + customer.getPhone());
            System.out.println("Address: " + customer.getAddress());
        } else {
            System.out.println("Customer not found!");
        }
    }

    private static void viewAllCustomers() throws SQLException {

        List<Customer> customers = customerService.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers found!");
            return;
        }

        for (Customer customer : customers) {
            System.out.println("\nCustomer ID: " + customer.getCustomerId());
            System.out.println("Name: " + customer.getCustomerName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Phone: " + customer.getPhone());
            System.out.println("Address: " + customer.getAddress());
        }
    }
}
