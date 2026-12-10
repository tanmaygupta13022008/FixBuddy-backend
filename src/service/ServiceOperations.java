package service;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class ServiceOperations {

    public static void showServices() {

        String sql = "SELECT * FROM services";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                System.out.println("\n===== AVAILABLE SERVICES =====");

                while (rs.next()) {

                    System.out.println(
                        rs.getInt("id") + ". " +
                        rs.getString("name") + " - Rs. " +
                        rs.getDouble("price")
                    );

                    System.out.println(rs.getString("description"));
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static boolean serviceExists(int serviceId) {

        String sql = "SELECT * FROM services WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, serviceId);

                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void findProviders(int serviceId, String location) {
        findProviders(serviceId, location, false);
    }

    public static void findProviders(
            int serviceId, String location, boolean verifiedOnly) {

        String sql = "SELECT * FROM providers "
                   + "WHERE service_id = ? AND location = ? "
                   + "AND available = TRUE ";

        if (verifiedOnly) {
            sql += "AND is_verified = TRUE ";
        }

        sql += "ORDER BY is_verified DESC, experience_years DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, serviceId);
                ps.setString(2, location);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    System.out.println("\n===== AVAILABLE PROVIDERS =====");

                    while (rs.next()) {

                        found = true;

                        String verifiedText = rs.getBoolean("is_verified")
                            ? "Yes" : "No";

                        System.out.println("----------------------");
                        System.out.println("Provider ID: " + rs.getInt("id"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Phone: " + rs.getString("phone"));
                        System.out.println("Location: " + rs.getString("location"));
                        System.out.println("Experience: " + rs.getInt("experience_years") + " years");
                        System.out.println("Verified: " + verifiedText);
                    }

                    if (!found) {
                        System.out.println("No providers found in this locality.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static boolean providerMatches(
        int providerId, int serviceId, String location) {
        return providerMatches(providerId, serviceId, location, false);
    }

    public static boolean providerMatches(
        int providerId, int serviceId, String location, boolean verifiedOnly) {

    String sql = "SELECT * FROM providers "
               + "WHERE id = ? AND service_id = ? "
               + "AND location = ? AND available = TRUE";

    if (verifiedOnly) {
        sql += " AND is_verified = TRUE";
    }

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, providerId);
            ps.setInt(2, serviceId);
            ps.setString(3, location);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}
}