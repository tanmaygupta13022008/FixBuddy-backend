# FixBuddy Backend

Java console backend application using JDBC and MySQL to manage customers, service providers, service bookings, and reviews.

## Features

### Customer
- Register and log in
- View available services and pricing
- Find available providers by service and locality (with experience and verification status)
- Book a service with date, address, and issue/job description
- View all bookings or filter bookings by status or date
- Cancel pending/accepted bookings
- Add ratings (1–5) and reviews for completed bookings
- View provider reviews and average ratings

### Provider
- Register (with service, locality, and years of experience) and log in
- View pending booking requests or all bookings
- Filter bookings by status or date
- Accept, reject, or mark bookings as completed
- Toggle availability status (Available / Unavailable)
- View own ratings and customer reviews

## Project Structure
- `src/Main.java` — Application entry point and authentication menus
- `src/database/DBConnection.java` — MySQL JDBC connection setup
- `src/model/` — `Customer` and `Provider` data models
- `src/service/`
  - `CustomerOperations.java`, `CustomerMenu.java` — Customer auth & menu
  - `ProviderOperations.java`, `ProviderMenu.java` — Provider auth, availability & menu
  - `ServiceOperations.java` — Service catalog & locality-based provider search
  - `BookingOperations.java` — Booking creation, status updates, filtering & cancellation
  - `ReviewOperations.java` — Review submission and provider rating display
- `lib/mysql-connector-j-26.10.0.jar` — MySQL Connector/J driver

## Tech Stack
- Java (JDK)
- MySQL + JDBC (`mysql-connector-j-26.10.0.jar`)

## Setup & Run

1. **Configure Database**
   Update the MySQL URL, username, and password in `src/database/DBConnection.java` (`jdbc:mysql://localhost:3306/fixbuddy`).

2. **Compile**
   ```bash
   mkdir -p out
   javac -cp "lib/mysql-connector-j-26.10.0.jar" -d out $(find src -name "*.java")
   ```

3. **Run**
   ```bash
   java -cp "out:lib/mysql-connector-j-26.10.0.jar" Main
   ```
   *(On Windows, use `;` instead of `:` in `-cp`.)*
