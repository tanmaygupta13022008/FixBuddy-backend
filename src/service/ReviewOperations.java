package service;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReviewOperations {

    public static void addReview(
            int bookingId, int customerId, int rating, String comment) {

        if (rating < 1 || rating > 5) {
            System.out.println("Rating must be between 1 and 5.");
            return;
        }

        String checkSql = "SELECT provider_id FROM bookings "
                        + "WHERE id = ? AND customer_id = ? AND status = 'Completed'";

        String insertSql = "INSERT INTO reviews "
                         + "(booking_id, customer_id, provider_id, rating, comment) "
                         + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            int providerId = -1;

            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, bookingId);
                checkPs.setInt(2, customerId);

                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        providerId = rs.getInt("provider_id");
                    } else {
                        System.out.println("Completed booking not found.");
                        return;
                    }
                }
            }

            try (PreparedStatement insertPs = con.prepareStatement(insertSql)) {
                insertPs.setInt(1, bookingId);
                insertPs.setInt(2, customerId);
                insertPs.setInt(3, providerId);
                insertPs.setInt(4, rating);
                insertPs.setString(5, comment);

                insertPs.executeUpdate();
                System.out.println("Review submitted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Could not submit review: " + e.getMessage());
        }
    }

    public static void showProviderReviews(int providerId) {

        String sql = "SELECT rating, comment FROM reviews WHERE provider_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, providerId);

                try (ResultSet rs = ps.executeQuery()) {

                    int count = 0;
                    int totalRating = 0;

                    System.out.println("\n===== PROVIDER REVIEWS =====");

                    while (rs.next()) {
                        count++;
                        int rating = rs.getInt("rating");
                        totalRating += rating;

                        System.out.println("----------------------");
                        System.out.println("Rating: " + rating + "/5");
                        System.out.println("Review: " + rs.getString("comment"));
                    }

                    if (count == 0) {
                        System.out.println("No reviews yet.");
                    } else {
                        double avg = (double) totalRating / count;
                        System.out.printf("----------------------%nAverage Rating: %.1f/5 (%d reviews)%n", avg, count);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
