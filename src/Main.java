import java.util.Scanner;
import java.sql.Connection;

import database.DBConnection;
import model.Customer;
import model.Provider;

import service.CustomerOperations;
import service.ProviderOperations;
import service.CustomerMenu;
import service.ProviderMenu;
import service.ServiceOperations;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Cannot start FixBuddy.");
            sc.close();
            return;
        }

        try {
            con.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Database connected successfully!");

        int choice = 0;

        do {
            System.out.println("\n========== FIXBUDDY ==========");
            System.out.println("1. Register as Customer");
            System.out.println("2. Login as Customer");
            System.out.println("3. Register as Provider");
            System.out.println("4. Login as Provider");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    registerCustomer(sc);
                    break;

                case 2:
                    Customer customer = loginCustomer(sc);

                    if (customer != null) {
                        CustomerMenu.showMenu(sc, customer);
                    }

                    break;

                case 3:
                    registerProvider(sc);
                    break;

                case 4:
                    Provider provider = loginProvider(sc);

                    if (provider != null) {
                        ProviderMenu.showMenu(sc, provider);
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using FixBuddy!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    public static void registerCustomer(Scanner sc) {

        System.out.println("\n===== CUSTOMER REGISTRATION =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        boolean result = CustomerOperations.registerCustomer(
            name, email, password, phone
        );

        if (result) {
            System.out.println("Customer registered successfully!");
        }
    }

    public static Customer loginCustomer(Scanner sc) {

        System.out.println("\n===== CUSTOMER LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Customer customer = CustomerOperations.loginCustomer(
            email, password
        );

        if (customer != null) {
            System.out.println("Welcome, " + customer.getName() + "!");
        } else {
            System.out.println("Invalid email or password.");
        }

        return customer;
    }

    public static void registerProvider(Scanner sc) {

        System.out.println("\n===== PROVIDER REGISTRATION =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        ServiceOperations.showServices();

        try {
            System.out.print("Enter Service ID: ");
            int serviceId = Integer.parseInt(sc.nextLine());

            if (!ServiceOperations.serviceExists(serviceId)) {
                System.out.println("Invalid service ID.");
                return;
            }

            System.out.print("Enter Your Locality: ");
            String location = sc.nextLine();

            System.out.print("Enter Experience (in years): ");
            int experienceYears = Integer.parseInt(sc.nextLine());

            if (experienceYears < 0) {
                System.out.println("Experience cannot be negative.");
                return;
            }

            boolean result = ProviderOperations.registerProvider(
                name, email, password, phone, serviceId, location, experienceYears
            );

            if (result) {
                System.out.println("Provider registered successfully!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        }
    }

    public static Provider loginProvider(Scanner sc) {

        System.out.println("\n===== PROVIDER LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Provider provider = ProviderOperations.loginProvider(
            email, password
        );

        if (provider != null) {
            System.out.println("Welcome, " + provider.getName() + "!");
        } else {
            System.out.println("Invalid email or password.");
        }

        return provider;
    }
}