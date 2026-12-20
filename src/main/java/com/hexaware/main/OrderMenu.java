
package com.hexaware.main;

import com.hexaware.model.Order;
import com.hexaware.service.impl.OrderServiceImpl;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class OrderMenu {

    private static final OrderServiceImpl orderService =
            new OrderServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ ORDER MANAGEMENT ------");
            System.out.println("1. Add Order");
            System.out.println("2. Search Order by ID");
            System.out.println("3. View All Orders");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1:
                        addOrder(scanner);
                        break;

                    case 2:
                        searchOrder(scanner);
                        break;

                    case 3:
                        viewAllOrders();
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

    private static void addOrder(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();

        System.out.print("Enter Order Date (YYYY-MM-DD): ");
        LocalDate orderDate = LocalDate.parse(scanner.next());

        System.out.print("Enter Weight: ");
        double weight = scanner.nextDouble();

        System.out.print("Is the order fragile? (true/false): ");
        boolean fragile = scanner.nextBoolean();

        Order order = new Order(
                0, customerId, orderDate, weight, fragile
        );

        orderService.addOrder(order);
    }

    private static void searchOrder(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Order ID: ");
        int id = scanner.nextInt();

        Order order = orderService.getOrderById(id);

        if (order != null) {
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Customer ID: " + order.getCustomerId());
            System.out.println("Order Date: " + order.getOrderDate());
            System.out.println("Weight: " + order.getWeight());
            System.out.println("Fragile: " + order.isFragile());
        } else {
            System.out.println("Order not found!");
        }
    }

    private static void viewAllOrders() throws SQLException {

        List<Order> orders = orderService.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (Order order : orders) {
            System.out.println("\nOrder ID: " + order.getOrderId());
            System.out.println("Customer ID: " + order.getCustomerId());
            System.out.println("Order Date: " + order.getOrderDate());
            System.out.println("Weight: " + order.getWeight());
            System.out.println("Fragile: " + order.isFragile());
        }
    }
}
