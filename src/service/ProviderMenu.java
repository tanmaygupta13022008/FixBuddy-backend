package service;

import model.Provider;
import java.util.Scanner;

public class ProviderMenu {

    public static void showMenu(Scanner sc, Provider provider) {

        int choice = 0;

        do {
            System.out.println("\n===== PROVIDER MENU =====");
            System.out.println("1. View Booking Requests");
            System.out.println("2. Accept Booking");
            System.out.println("3. Reject Booking");
            System.out.println("4. View My Bookings");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    BookingOperations.showProviderBookings(provider.getId());
                    break;

                case 2:
                    System.out.print("Enter Booking ID to accept: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.updateBookingStatus(
                            bookingId, provider.getId(), "Accepted"
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 3:
                    System.out.print("Enter Booking ID to reject: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.updateBookingStatus(
                            bookingId, provider.getId(), "Rejected"
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 4:
                    BookingOperations.showProviderBookings(provider.getId());
                    break;

                case 5:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}