package service;

import database.DBConnection;
import model.Provider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProviderOperations {

    public static boolean registerProvider(
            String name, String email, String password,
            String phone, int serviceId, String location,
            int experienceYears) {

        String sql = "INSERT INTO providers "
                   + "(name, email, password, phone, service_id, location, "
                   + "experience_years, is_verified, available) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, FALSE, TRUE)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, password);
                ps.setString(4, phone);
                ps.setInt(5, serviceId);
                ps.setString(6, location);
                ps.setInt(7, experienceYears);

                ps.executeUpdate();
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Registration failed: " + e.getMessage());
            return false;
        }
    }

    public static Provider loginProvider(String email, String password) {

        String sql = "SELECT * FROM providers WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Provider(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getInt("service_id"),
                            rs.getString("location"),
                            rs.getInt("experience_years"),
                            rs.getBoolean("is_verified"),
                            rs.getBoolean("available")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static boolean toggleAvailability(int providerId, boolean newStatus) {

        String sql = "UPDATE providers SET available = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setBoolean(1, newStatus);
                ps.setInt(2, providerId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println(
                        "Availability updated to: " +
                        (newStatus ? "Available" : "Not Available")
                    );
                    return true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed to update availability: " + e.getMessage());
        }

        return false;
    }
}