
package com.hexaware.main;

import com.hexaware.model.ScanEvent;
import com.hexaware.service.impl.ScanEventServiceImpl;
import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.InvalidScanSequenceException;
import com.hexaware.exception.DeliveredShipmentModificationException;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class ScanEventMenu {

    private static final ScanEventServiceImpl scanService =
            new ScanEventServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ SCAN EVENT MANAGEMENT ------");
            System.out.println("1. Record Scan Event");
            System.out.println("2. View Scan Events by Shipment ID");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1:
                        recordScan(scanner);
                        break;

                    case 2:
                        viewScanEvents(scanner);
                        break;

                    case 0:
                        System.out.println("Returning to Main Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException |
                     InvalidScanSequenceException |
                     DeliveredShipmentModificationException e) {
                System.out.println("Scan error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void recordScan(Scanner scanner)
            throws SQLException, RecordNotFoundException,
            InvalidScanSequenceException,
            DeliveredShipmentModificationException {

        System.out.print("Enter Shipment ID: ");
        int shipmentId = scanner.nextInt();

        System.out.print("Enter Hub ID: ");
        int hubId = scanner.nextInt();

        scanner.nextLine();

        System.out.println("\nSelect Scan Status:");
        System.out.println("1. InTransit");
        System.out.println("2. OutForDelivery");
        System.out.println("3. Delivered");
        System.out.print("Enter choice: ");

        int statusChoice = scanner.nextInt();
        scanner.nextLine();

        String status;

        switch (statusChoice) {
            case 1:
                status = "InTransit";
                break;
            case 2:
                status = "OutForDelivery";
                break;
            case 3:
                status = "Delivered";
                break;
            default:
                System.out.println("Invalid status!");
                return;
        }

        System.out.print("Enter remarks: ");
        String remarks = scanner.nextLine();

        ScanEvent scanEvent = new ScanEvent(
                0,
                shipmentId,
                hubId,
                status,
                LocalDateTime.now(),
                remarks
        );

        scanService.recordScan(scanEvent);

        System.out.println("Scan event recorded successfully!");
        System.out.println("Shipment status updated to: " + status);
    }

    private static void viewScanEvents(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Shipment ID: ");
        int shipmentId = scanner.nextInt();

        List<ScanEvent> events =
                scanService.getScanEventsByShipmentId(shipmentId);

        if (events.isEmpty()) {
            System.out.println("No scan events found!");
            return;
        }

        for (ScanEvent event : events) {
            System.out.println("\nScan ID: " + event.getScanId());
            System.out.println("Shipment ID: " + event.getShipmentId());
            System.out.println("Hub ID: " + event.getHubId());
            System.out.println("Status: " + event.getScanStatus());
            System.out.println("Scan Time: " + event.getScanTime());
            System.out.println("Remarks: " + event.getRemarks());
        }
    }
}
