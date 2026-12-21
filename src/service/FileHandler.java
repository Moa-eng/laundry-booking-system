package service;

import enums.TimeSlot;
import model.Booking;
import model.User;
import service.UserService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private List<Booking> bookingList;
    Path file = Paths.get("bookings.txt");

    public void saveBookingToFile(Booking booking) throws IOException {

        String line = booking.getUserId().getId() + ","
                + booking.getDate() + ","
                + booking.getSlot().getText();

        Files.writeString(
                file,
                line + "\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }

    public void updateFile(List<Booking> bookings) throws IOException{
        List<String> lines = new ArrayList<>();
        for(Booking booking : bookings) {
            String line = booking.getUserId().getId() + ","
                    + booking.getDate() + ","
                    +booking.getSlot().getText();
            lines.add(line);
        }
        Files.write(
                file,
                lines,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }

        public List<Booking> loadBookingFromFile(UserService userService) throws IOException {
            List<Booking> loadedBookings = new ArrayList<>();

            if (!Files.exists(file)) {
                return loadedBookings;
            }

            List<String> lines = Files.readAllLines(file);


            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String userId = parts[0].trim();
                    LocalDate date = LocalDate.parse(parts[1].trim());
                    TimeSlot slot = TimeSlot.valueOf(parts[2].trim());

                    User user = userService.getUserById(userId);

                    if (user != null) {
                        loadedBookings.add(new Booking(user, date, slot));
                    }
                }
            }
            return loadedBookings;

        }
}