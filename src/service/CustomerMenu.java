package service;

import model.Customer;
import java.util.Scanner;

public class CustomerMenu {

    public static void showMenu(Scanner sc, Customer customer) {

        int choice = 0;

        do {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. View Services");
            System.out.println("2. Find Providers by Locality");
            System.out.println("3. Book a Service");
            System.out.println("4. View My Bookings");
            System.out.println("5. Filter My Bookings");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Add Review");
            System.out.println("8. View Provider Reviews");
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
                    ServiceOperations.showServices();
                    break;

                case 2:
                    findProviders(sc);
                    break;

                case 3:
                    bookService(sc, customer.getId());
                    break;

                case 4:
                    BookingOperations.showCustomerBookings(customer.getId());
                    break;

                case 5:
                    filterBookings(sc, customer.getId());
                    break;

                case 6:
                    System.out.print("Enter Booking ID: ");

                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());

                        BookingOperations.cancelBooking(
                                bookingId, customer.getId());

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid booking ID.");
                    }

                    break;

                case 7:
                    addReview(sc, customer.getId());
                    break;

                case 8:
                    viewProviderReviews(sc);
                    break;

                case 9:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);
    }

    public static void findProviders(Scanner sc) {

        ServiceOperations.showServices();

        try {
            System.out.print("\nEnter Service ID: ");
            int serviceId = Integer.parseInt(sc.nextLine());

            if (!ServiceOperations.serviceExists(serviceId)) {
                System.out.println("Invalid service ID.");
                return;
            }

            System.out.print("Enter your locality: ");
            String location = sc.nextLine();

            System.out.print("Show only verified providers? (yes/no): ");
            boolean verifiedOnly = sc.nextLine().trim().equalsIgnoreCase("yes");

            ServiceOperations.findProviders(serviceId, location, verifiedOnly);

        } catch (NumberFormatException e) {
            System.out.println("Invalid service ID.");
        }
    }

    public static void bookService(Scanner sc, int customerId) {

        ServiceOperations.showServices();

        try {
            System.out.print("\nEnter Service ID: ");
            int serviceId = Integer.parseInt(sc.nextLine());

            if (!ServiceOperations.serviceExists(serviceId)) {
                System.out.println("Invalid service ID.");
                return;
            }

            System.out.print("Enter your locality: ");
            String location = sc.nextLine();

            System.out.print("Show only verified providers? (yes/no): ");
            boolean verifiedOnly = sc.nextLine().trim().equalsIgnoreCase("yes");

            ServiceOperations.findProviders(serviceId, location, verifiedOnly);

            System.out.print("\nEnter Provider ID: ");
            int providerId = Integer.parseInt(sc.nextLine());
            if (!ServiceOperations.providerMatches(
                    providerId, serviceId, location, verifiedOnly)) {

                System.out.println("Invalid provider for this service or locality.");
                return;
            }

            System.out.print("Enter Booking Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Full Service Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Issue / Job Description: ");
            String issueDescription = sc.nextLine();

            BookingOperations.addBooking(
                    customerId, providerId, serviceId, date, address, issueDescription);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        }
    }

    public static void addReview(Scanner sc, int customerId) {

        try {
            System.out.print("Enter Completed Booking ID: ");
            int bookingId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Rating (1 to 5): ");
            int rating = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Review Comment: ");
            String comment = sc.nextLine();

            ReviewOperations.addReview(bookingId, customerId, rating, comment);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        }
    }

    public static void viewProviderReviews(Scanner sc) {

        try {
            System.out.print("Enter Provider ID: ");
            int providerId = Integer.parseInt(sc.nextLine());

            ReviewOperations.showProviderReviews(providerId);

        } catch (NumberFormatException e) {
            System.out.println("Invalid provider ID.");
        }
    }

    public static void filterBookings(Scanner sc, int customerId) {

        System.out.println("\n===== FILTER MY BOOKINGS =====");
        System.out.println("1. Filter by Status (Pending / Accepted / Rejected / Completed / Cancelled)");
        System.out.println("2. Filter by Date (YYYY-MM-DD)");
        System.out.print("Enter choice: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.print("Enter Status: ");
                String status = sc.nextLine().trim();
                BookingOperations.showCustomerBookingsByStatus(customerId, status);
            } else if (choice == 2) {
                System.out.print("Enter Date (YYYY-MM-DD): ");
                String date = sc.nextLine().trim();
                BookingOperations.showCustomerBookingsByDate(customerId, date);
            } else {
                System.out.println("Invalid choice!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number.");
        }
    }
}
