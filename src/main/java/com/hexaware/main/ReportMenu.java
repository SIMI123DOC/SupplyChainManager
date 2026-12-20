
package com.hexaware.main;

import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;

public class ReportMenu {

    public static void display(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n------ REPORTS MANAGEMENT ------");
            System.out.println("1. On-Time Delivery Percentage Per Carrier");
            System.out.println("2. Average Transit Time Per Route");
            System.out.println("3. Exception Cases By Type");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showOnTimeDeliveryReport();
                    break;

                case 2:
                    showAverageTransitReport();
                    break;

                case 3:
                    showExceptionReport();
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // R1: On-time delivery percentage per carrier
    private static void showOnTimeDeliveryReport() {

        String sql = """
                SELECT
                    c.carrier_id,
                    c.carrier_name,
                    COUNT(s.shipment_id) AS total_delivered,
                    SUM(CASE
                        WHEN s.actual_delivery <= s.estimated_delivery
                        THEN 1 ELSE 0
                    END) AS on_time_deliveries,
                    ROUND(
                        SUM(CASE
                            WHEN s.actual_delivery <= s.estimated_delivery
                            THEN 1 ELSE 0
                        END) * 100.0 / COUNT(s.shipment_id), 2
                    ) AS on_time_percentage
                FROM Carrier c
                JOIN Shipment s ON c.carrier_id = s.carrier_id
                WHERE s.shipment_status = 'Delivered'
                GROUP BY c.carrier_id, c.carrier_name
                """;

        executeReport(sql);
    }

    // R2: Average transit time per route
    private static void showAverageTransitReport() {

        String sql = """
                SELECT
                    oh.hub_name AS origin_hub,
                    dh.hub_name AS destination_hub,
                    ROUND(AVG(
                        TIMESTAMPDIFF(
                            HOUR, s.created_at, s.actual_delivery
                        )
                    ), 2) AS average_transit_hours
                FROM Shipment s
                JOIN Hub oh ON s.origin_hub_id = oh.hub_id
                JOIN Hub dh ON s.destination_hub_id = dh.hub_id
                WHERE s.actual_delivery IS NOT NULL
                GROUP BY oh.hub_name, dh.hub_name
                """;

        executeReport(sql);
    }

    // R3: Exception cases by type
    private static void showExceptionReport() {

        String sql = """
                SELECT
                    exception_type,
                    COUNT(*) AS total_exceptions
                FROM Exception_Case
                GROUP BY exception_type
                """;

        executeReport(sql);
    }

    // Common method to execute and display reports
    private static void executeReport(String sql) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            ResultSetMetaData metadata = resultSet.getMetaData();
            int columnCount = metadata.getColumnCount();

            System.out.println("\n---------- REPORT OUTPUT ----------");

            for (int i = 1; i <= columnCount; i++) {
                System.out.printf("%-28s", metadata.getColumnLabel(i));
            }

            System.out.println();
            System.out.println("------------------------------------------------");

            boolean found = false;

            while (resultSet.next()) {
                found = true;

                for (int i = 1; i <= columnCount; i++) {
                    System.out.printf(
                            "%-28s",
                            String.valueOf(resultSet.getObject(i))
                    );
                }

                System.out.println();
            }

            if (!found) {
                System.out.println("No records found.");
            }

        } catch (SQLException e) {
            System.out.println("Report error: " + e.getMessage());
        }
    }
}
