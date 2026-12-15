# 🧺 Laundry Booking System

A console-based laundry room booking system for a housing association, developed in Java. The system handles role-based login for residents and caretakers, time slot reservations, issue reporting, and file-based data persistence.

## ✨ Features

### For Residents
* Log in using a user ID.
* View available laundry time slots.
* Book and cancel personal reservations.
* Submit problem reports for the laundry room.

### For Caretakers
* View all current bookings across the system.
* Cancel any booking when necessary.
* View submitted problem reports.
* Set the laundry room status to "Out of Order" or "Operational".

## 🛠️ Technologies & Tools
* **Language:** Java (e.g., Java 21)
* **Data Persistence:** Text files (`java.io` / `java.nio`)
* **Version Control:** Git & GitHub

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 17 or higher installed.

### Installation & Execution
1. Clone the repository to your local machine:
   ```bash
   git clone https://github.com/Moa-eng/laundry-booking-system.git
   ```
2. Compile and run the application (or open the project in IntelliJ IDEA / Eclipse and run `Main.java`):
   ```bash
   javac src/main.java
   ```

## 📂 Project Structure
* `Main.java` – Entry point of the application.
* `Menu.java` – Handles the console user interface and menu navigation.
* `User.java` / `UserRole.java` – Represents users and their assigned roles.
* `Booking.java` / `BookingService.java` – Core logic for creating, viewing, and managing bookings.
* `ProblemReport.java` – Data model for reported issues.
* `FileHandler.java` – Handles saving and loading data to and from text files.

## 👥 Authors
* [Karolina Huang](https://github.com/karolinarh)
* [Lovisa Stålnacke](https://github.com/LovisaStalnacke)
* [Moa Englund](https://github.com/Moa-eng)
