
package com.hexaware.main;

import com.hexaware.model.Shipment;
import com.hexaware.service.impl.ShipmentServiceImpl;
import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.FragileCarrierException;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShipmentMenu {

    private static final ShipmentServiceImpl shipmentService =
            new ShipmentServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ SHIPMENT MANAGEMENT ------");
            System.out.println("1. Create Shipment");
            System.out.println("2. Search Shipment by ID");
            System.out.println("3. View All Shipments");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1:
                        createShipment(scanner);
                        break;

                    case 2:
                        searchShipment(scanner);
                        break;

                    case 3:
                        viewAllShipments();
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
                System.out.println("Invalid input: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void createShipment(Scanner scanner)
            throws SQLException {

        try {
            System.out.print("Enter Carrier ID: ");
            int carrierId = scanner.nextInt();

            System.out.print("Enter Origin Hub ID: ");
            int originHubId = scanner.nextInt();

            System.out.print("Enter Destination Hub ID: ");
            int destinationHubId = scanner.nextInt();

            scanner.nextLine();

            System.out.print(
                    "Enter Estimated Delivery (yyyy-MM-dd HH:mm): ");
            LocalDateTime estimatedDelivery =
                    LocalDateTime.parse(
                            scanner.nextLine().replace(" ", "T")
                    );

            System.out.print("Enter number of orders to link: ");
            int count = scanner.nextInt();

            List<Integer> orderIds = new ArrayList<>();

            for (int i = 1; i <= count; i++) {
                System.out.print("Enter Order ID " + i + ": ");
                orderIds.add(scanner.nextInt());
            }

            Shipment shipment = new Shipment(
                    0,
                    carrierId,
                    originHubId,
                    destinationHubId,
                    "Created",
                    LocalDateTime.now(),
                    estimatedDelivery,
                    null
            );

            shipmentService.createShipment(shipment, orderIds);

            System.out.println("Shipment created successfully!");

        } catch (RecordNotFoundException | FragileCarrierException e) {
            System.out.println("Shipment error: " + e.getMessage());
        }
    }

    private static void searchShipment(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Shipment ID: ");
        int id = scanner.nextInt();

        Shipment shipment = shipmentService.getShipmentById(id);

        if (shipment != null) {
            System.out.println("\nShipment ID: " + shipment.getShipmentId());
            System.out.println("Carrier ID: " + shipment.getCarrierId());
            System.out.println("Origin Hub ID: " + shipment.getOriginHubId());
            System.out.println("Destination Hub ID: " + shipment.getDestinationHubId());
            System.out.println("Status: " + shipment.getShipmentStatus());
            System.out.println("Estimated Delivery: " + shipment.getEstimatedDelivery());
        } else {
            System.out.println("Shipment not found!");
        }
    }

    private static void viewAllShipments() throws SQLException {

        List<Shipment> shipments = shipmentService.getAllShipmentsUsingProcedure();

        if (shipments.isEmpty()) {
            System.out.println("No shipments found!");
            return;
        }

        for (Shipment shipment : shipments) {
            System.out.println("\nShipment ID: " + shipment.getShipmentId());
            System.out.println("Carrier ID: " + shipment.getCarrierId());
            System.out.println("Origin Hub ID: " + shipment.getOriginHubId());
            System.out.println("Destination Hub ID: " + shipment.getDestinationHubId());
            System.out.println("Status: " + shipment.getShipmentStatus());
            System.out.println("Estimated Delivery: " + shipment.getEstimatedDelivery());
        }
    }
}
