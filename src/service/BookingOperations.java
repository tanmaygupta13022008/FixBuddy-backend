package service;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class BookingOperations {

    public static void addBooking(
            int customerId, int providerId,
            int serviceId, String date, String address, String issueDescription) {

        String sql = "INSERT INTO bookings "
                + "(customer_id, provider_id, service_id, booking_date, address, issue_description) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Date bookingDate = Date.valueOf(date);

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, customerId);
                    ps.setInt(2, providerId);
                    ps.setInt(3, serviceId);
                    ps.setDate(4, bookingDate);
                    ps.setString(5, address);
                    ps.setString(6, issueDescription);

                    ps.executeUpdate();

                    System.out.println("Booking created successfully!");
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date. Use YYYY-MM-DD.");
        } catch (SQLException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    public static void showCustomerBookings(int customerId) {

        String sql = "SELECT * FROM bookings WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, customerId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    System.out.println("\n===== MY BOOKINGS =====");

                    while (rs.next()) {

                        found = true;

                        System.out.println("----------------------");
                        System.out.println("Booking ID: " + rs.getInt("id"));
                        System.out.println("Provider ID: " + rs.getInt("provider_id"));
                        System.out.println("Service ID: " + rs.getInt("service_id"));
                        System.out.println("Date: " + rs.getDate("booking_date"));
                        System.out.println("Address: " + rs.getString("address"));
                        System.out.println("Issue: " + rs.getString("issue_description"));
                        System.out.println("Status: " + rs.getString("status"));
                    }

                    if (!found) {
                        System.out.println("No bookings found.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void cancelBooking(int bookingId, int customerId) {

        String sql = "UPDATE bookings SET status = 'Cancelled' "
                + "WHERE id = ? AND customer_id = ? "
                + "AND status IN ('Pending', 'Accepted')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, bookingId);
                ps.setInt(2, customerId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Booking cancelled successfully!");
                } else {
                    System.out.println("Booking not found or cannot be cancelled.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void showProviderBookings(int providerId) {

        String sql = "SELECT * FROM bookings WHERE provider_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, providerId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    System.out.println("\n===== BOOKING REQUESTS =====");

                    while (rs.next()) {

                        found = true;

                        System.out.println("----------------------");
                        System.out.println("Booking ID: " + rs.getInt("id"));
                        System.out.println("Customer ID: " + rs.getInt("customer_id"));
                        System.out.println("Service ID: " + rs.getInt("service_id"));
                        System.out.println("Date: " + rs.getDate("booking_date"));
                        System.out.println("Address: " + rs.getString("address"));
                        System.out.println("Issue: " + rs.getString("issue_description"));
                        System.out.println("Status: " + rs.getString("status"));
                    }

                    if (!found) {
                        System.out.println("No booking requests found.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateBookingStatus(
            int bookingId, int providerId, String status) {

        String sql = "UPDATE bookings SET status = ? "
                + "WHERE id = ? AND provider_id = ? AND status = 'Pending'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, status);
                ps.setInt(2, bookingId);
                ps.setInt(3, providerId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Booking " + status.toLowerCase() + " successfully!");
                } else {
                    System.out.println("Booking not found or already processed.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void completeBooking(int bookingId, int providerId) {

        String sql = "UPDATE bookings SET status = 'Completed' "
                   + "WHERE id = ? AND provider_id = ? AND status = 'Accepted'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, bookingId);
                ps.setInt(2, providerId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Booking marked as completed!");
                } else {
                    System.out.println("Booking not found or not accepted yet.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
