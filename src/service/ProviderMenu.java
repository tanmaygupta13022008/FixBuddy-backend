package service;

import model.Provider;
import java.util.Scanner;

public class ProviderMenu {

    public static void showMenu(Scanner sc, Provider provider) {

        int choice = 0;

        do {
            System.out.println("\n===== PROVIDER MENU =====");
            System.out.println("Availability: " + (provider.isAvailable() ? "Available" : "Not Available"));
            System.out.println("Verified: " + (provider.isVerified() ? "Yes" : "No")
                    + " | Experience: " + provider.getExperienceYears() + " years");
            System.out.println("1. View Pending Booking Requests");
            System.out.println("2. Accept Booking");
            System.out.println("3. Reject Booking");
            System.out.println("4. Complete Booking");
            System.out.println("5. View All My Bookings");
            System.out.println("6. Filter My Bookings");
            System.out.println("7. Toggle Availability");
            System.out.println("8. View My Reviews");
            System.out.println("9. Logout");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    BookingOperations.showProviderBookingsByStatus(provider.getId(), "Pending");
                    break;

                case 2:
                    System.out.print("Enter Booking ID to accept: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.updateBookingStatus(
                                bookingId, provider.getId(), "Accepted");

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 3:
                    System.out.print("Enter Booking ID to reject: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.updateBookingStatus(
                                bookingId, provider.getId(), "Rejected");

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 4:
                    System.out.print("Enter Booking ID to complete: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.completeBooking(bookingId, provider.getId());

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 5:
                    BookingOperations.showProviderBookings(provider.getId());
                    break;

                case 6:
                    filterBookings(sc, provider.getId());
                    break;

                case 7:
                    boolean newStatus = !provider.isAvailable();
                    if (ProviderOperations.toggleAvailability(provider.getId(), newStatus)) {
                        provider.setAvailable(newStatus);
                    }
                    break;

                case 8:
                    ReviewOperations.showProviderReviews(provider.getId());
                    break;

                case 9:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);
    }

    public static void filterBookings(Scanner sc, int providerId) {

        System.out.println("\n===== FILTER MY BOOKINGS =====");
        System.out.println("1. Filter by Status (Pending / Accepted / Rejected / Completed / Cancelled)");
        System.out.println("2. Filter by Date (YYYY-MM-DD)");
        System.out.print("Enter choice: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.print("Enter Status: ");
                String status = sc.nextLine().trim();
                BookingOperations.showProviderBookingsByStatus(providerId, status);
            } else if (choice == 2) {
                System.out.print("Enter Date (YYYY-MM-DD): ");
                String date = sc.nextLine().trim();
                BookingOperations.showProviderBookingsByDate(providerId, date);
            } else {
                System.out.println("Invalid choice!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number.");
        }
    }
}
