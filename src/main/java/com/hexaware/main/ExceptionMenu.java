
package com.hexaware.main;

import com.hexaware.model.ExceptionCase;
import com.hexaware.service.impl.ExceptionServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class ExceptionMenu {

    private static final ExceptionServiceImpl exceptionService =
            new ExceptionServiceImpl();

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ EXCEPTION MANAGEMENT ------");
            System.out.println("1. Check Delayed Shipments");
            System.out.println("2. View All Exceptions");
            System.out.println("3. Resolve Exception");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            try {
                switch (choice) {

                    case 1:
                        checkDelayedShipments();
                        break;

                    case 2:
                        viewAllExceptions();
                        break;

                    case 3:
                        resolveException(scanner);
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

    private static void checkDelayedShipments()
            throws SQLException {

        exceptionService.checkDelayedShipments();

        System.out.println("Delayed shipment check completed!");
    }

    private static void viewAllExceptions()
            throws SQLException {

        List<ExceptionCase> exceptions =
                exceptionService.getAllExceptions();

        if (exceptions.isEmpty()) {
            System.out.println("No exceptions found!");
            return;
        }

        for (ExceptionCase exception : exceptions) {

            System.out.println("\nException ID: "
                    + exception.getExceptionId());

            System.out.println("Shipment ID: "
                    + exception.getShipmentId());

            System.out.println("Exception Type: "
                    + exception.getExceptionType());

            System.out.println("Description: "
                    + exception.getDescription());

            System.out.println("Status: "
                    + exception.getExceptionStatus());

            System.out.println("Created At: "
                    + exception.getCreatedAt());

            System.out.println("Resolved At: "
                    + exception.getResolvedAt());
        }
    }

    private static void resolveException(Scanner scanner)
            throws SQLException {

        System.out.print("Enter Exception ID: ");
        int exceptionId = scanner.nextInt();

        exceptionService.resolveException(exceptionId);

        System.out.println("Exception resolved successfully!");
    }
}
