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
   javac src/Main.java
   ```


## 🚀 Usage

1. **Start the application:** Run `Main.java` to view the welcome banner and opening hours (`06:00–22:00`).
2. **Select Role:** Choose `1` for **Resident**, `2` for **Caretaker**, or `0` to exit the program.
3. **Log In:** Enter your User ID / apartment number and PIN code (enter `0` at any time to return to the Role Menu).

### 🏠 Resident Menu
* **1. Book laundry room:** Enter a future date (`YYYY-MM-DD`), view available/booked time slots, and select a slot (`1–4`).
* **2. Show bookings:** View all your upcoming bookings.
* **3. Cancel booking:** Select one of your active bookings from the numbered list to cancel it.
* **4. Report a problem:** Submit a fault description that is sent directly to the caretaker.

### 🔧 Caretaker Menu
* **1. Show problem reports:** View all fault reports submitted by residents along with their status (`Resolved` / `Unresolved`).
* **2. Handle laundry room status:** Toggle the laundry room status between `[IN USE]` and `[OUT OF ORDER]`.
* **3. Handle problem reports:** Select a report by number and mark it as resolved.
* **4. Show residents bookings:** View all bookings across the entire building.

---

## 🔑 Test Accounts

| Role | User ID | PIN |
| :--- | :--- | :--- |
| **Resident** | `1001` | `1234` |
| **Resident** | `1002` | `1234` |
| **Resident** | `1003` | `1234` |
| **Caretaker** | `0000` | `1234` |


## 📂 Project Structure
```laundry-booking-system/
├── src/
│   ├── enums/
│   │   ├── TimeSlot.java             # Available laundry time slots (06:00–22:00)
│   │   └── UserRole.java             # Defines user roles (RESIDENT, CARETAKER)
│   ├── model/
│   │   ├── Booking.java              # Data model for a laundry room booking
│   │   ├── ProblemReport.java        # Data model for reported faults
│   │   └── User.java                 # Data model for system users
│   ├── service/
│   │   ├── BookingService.java       # Core logic for creating, viewing, and canceling bookings
│   │   ├── FileHandler.java          # Saves and loads booking data to/from bookings.txt
│   │   ├── ProblemReportService.java # Manages fault reports and resolution status
│   │   └── UserService.java          # Handles user authentication and login validation
│   ├── ui/
│   │   ├── Menu.java                 # Console menus and navigation loops
│   │   └── MenuActions.java          # Handles user input and menu actions
│   └── Main.java                     # Entry point of the application
├── .gitignore                        # Ignores local build files and bookings.txt
└── README.md                         # Project documentation
```
## 👥 Authors
* [Karolina Huang](https://github.com/karolinarh)
* [Lovisa Stålnacke](https://github.com/LovisaStalnacke)
* [Moa Englund](https://github.com/Moa-eng)
