
package com.hexaware.main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println(" SUPPLY CHAIN SHIPMENT TRACKING SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Order Management");
            System.out.println("3. Shipment Management");
            System.out.println("4. Scan Event Management");
            System.out.println("5. Freight Charge Management");
            System.out.println("6. Exception Management");
            System.out.println("7. Reports");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    CustomerMenu.display(scanner);
                    break;

                case 2:
                    OrderMenu.display(scanner);
                    break;

                case 3:
                    ShipmentMenu.display(scanner);
                    break;
                case 4:
                    ScanEventMenu.display(scanner);
                    break;

                case 5:
                    FreightChargeMenu.display(scanner);
                    break;

                case 6:
                    ExceptionMenu.display(scanner);
                    break;

                case 7:
                    ReportMenu.display(scanner);
                    break;

                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
