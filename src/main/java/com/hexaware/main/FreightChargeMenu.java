
package com.hexaware.main;

import com.hexaware.model.FreightCharge;
import com.hexaware.service.impl.FreightChargeServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class FreightChargeMenu {

    private static final FreightChargeServiceImpl freightService =
            new FreightChargeServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ FREIGHT CHARGE MANAGEMENT ------");
            System.out.println("1. Calculate Freight Charge");
            System.out.println("2. Search Freight Charge by Shipment ID");
            System.out.println("3. View All Freight Charges");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            try {
                switch (choice) {

                    case 1:
                        calculateCharge(scanner);
                        break;

                    case 2:
                        searchCharge(scanner);
                        break;

                    case 3:
                        viewAllCharges();
                        break;

                    case 0:
                        System.out.println("Returning to Main Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void calculateCharge(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Shipment ID: ");
        int shipmentId = scanner.nextInt();

        freightService.calculateFreightCharge(shipmentId);

        FreightCharge charge =
                freightService.getFreightChargeByShipmentId(shipmentId);

        if (charge != null) {
            System.out.println("\nFreight charge calculated successfully!");
            System.out.println("Shipment ID: " + charge.getShipmentId());
            System.out.println("Total Weight: " + charge.getTotalWeight());
            System.out.println("Charge Amount: Rs. " + charge.getChargeAmount());
        } else {
            System.out.println("Freight charge not found!");
        }
    }

    private static void searchCharge(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Shipment ID: ");
        int shipmentId = scanner.nextInt();

        FreightCharge charge =
                freightService.getFreightChargeByShipmentId(shipmentId);

        if (charge != null) {
            System.out.println("\nCharge ID: " + charge.getChargeId());
            System.out.println("Shipment ID: " + charge.getShipmentId());
            System.out.println("Total Weight: " + charge.getTotalWeight());
            System.out.println("Charge Amount: Rs. " + charge.getChargeAmount());
            System.out.println("Calculated At: " + charge.getCalculatedAt());
        } else {
            System.out.println("Freight charge not found!");
        }
    }

    private static void viewAllCharges() throws SQLException {

        // Fetch freight charges using MySQL stored procedure
        List<FreightCharge> charges =
                freightService.getAllFreightChargesUsingProcedure();

        if (charges.isEmpty()) {
            System.out.println("No freight charges found!");
            return;
        }

        for (FreightCharge charge : charges) {
            System.out.println("\nCharge ID: " + charge.getChargeId());
            System.out.println("Shipment ID: " + charge.getShipmentId());
            System.out.println("Total Weight: " + charge.getTotalWeight());
            System.out.println("Charge Amount: Rs. " + charge.getChargeAmount());
            System.out.println("Calculated At: " + charge.getCalculatedAt());
        }
    }
}
