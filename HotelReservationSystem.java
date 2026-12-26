import java.io.*;
import java.util.*;

class Room {
    private int roomNumber;
    private String category;
    private double pricePerNight;

    public Room(int roomNumber, String category, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getCategory() { return category; }
    public double getPricePerNight() { return pricePerNight; }
}

class Booking {
    private int bookingId;
    private String customerName;
    private int roomNumber;
    private int nights;
    private double totalAmount;

    public Booking(int bookingId, String customerName, int roomNumber,
                   int nights, double totalAmount) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.nights = nights;
        this.totalAmount = totalAmount;
    }

    public int getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public int getRoomNumber() { return roomNumber; }
    public int getNights() { return nights; }
    public double getTotalAmount() { return totalAmount; }
}

public class HotelReservationSystem {
    private static final String FILE_NAME = "bookings.txt";
    private static final ArrayList<Room> rooms = new ArrayList<>();
    private static final ArrayList<Booking> bookings = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    private static int nextBookingId = 1001;

    public static void main(String[] args) {
        createRooms();
        loadBookings();

        int choice;
        do {
            System.out.println("\n========== HOTEL RESERVATION SYSTEM ==========");
            System.out.println("1. View Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel a Booking");
            System.out.println("5. View All Bookings");
            System.out.println("6. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: viewRooms(false); break;
                case 2: viewRooms(true); break;
                case 3: bookRoom(); break;
                case 4: cancelBooking(); break;
                case 5: viewBookings(); break;
                case 6:
                    saveBookings();
                    System.out.println("Thank you for using Hotel Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        } while (choice != 6);
    }

    private static void createRooms() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(103, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
    }

    private static void viewRooms(boolean availableOnly) {
        System.out.println("\n---------------- ROOM LIST ----------------");
        System.out.printf("%-12s %-15s %-15s %-12s%n",
                "Room No.", "Category", "Price/Night", "Status");
        for (Room room : rooms) {
            boolean booked = isRoomBooked(room.getRoomNumber());
            if (!availableOnly || !booked) {
                System.out.printf("%-12d %-15s Rs.%-12.2f %-12s%n",
                        room.getRoomNumber(), room.getCategory(),
                        room.getPricePerNight(), booked ? "Booked" : "Available");
            }
        }
        if (availableOnly) {
            System.out.println("(Only currently available rooms are shown.)");
        }
    }

    private static void bookRoom() {
        viewRooms(true);
        int roomNo = readInt("Enter room number to book: ");
        Room selectedRoom = findRoom(roomNo);

        if (selectedRoom == null) {
            System.out.println("Room number does not exist.");
            return;
        }
        if (isRoomBooked(roomNo)) {
            System.out.println("Sorry, this room is already booked.");
            return;
        }

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine().trim();
        if (customerName.isEmpty() || customerName.contains("|")) {
            System.out.println("Name cannot be empty or contain the | character.");
            return;
        }

        int nights = readInt("Enter number of nights: ");
        if (nights <= 0) {
            System.out.println("Number of nights must be at least 1.");
            return;
        }

        double total = selectedRoom.getPricePerNight() * nights;
        System.out.printf("Total amount: Rs.%.2f%n", total);
        System.out.print("Confirm simulated payment? (Y/N): ");
        String payment = sc.nextLine().trim();

        if (!payment.equalsIgnoreCase("Y")) {
            System.out.println("Payment cancelled. No booking was created.");
            return;
        }

        Booking booking = new Booking(nextBookingId++, customerName,
                roomNo, nights, total);
        bookings.add(booking);
        saveBookings();

        System.out.println("Payment successful (simulation).");
        System.out.println("Room booked successfully!");
        System.out.println("Your booking ID is: " + booking.getBookingId());
    }

    private static void cancelBooking() {
        int id = readInt("Enter booking ID to cancel: ");
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId() == id) {
                bookings.remove(i);
                saveBookings();
                System.out.println("Booking cancelled successfully.");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\n---------------- BOOKING DETAILS ----------------");
        System.out.printf("%-10s %-22s %-10s %-10s %-14s%n",
                "ID", "Customer", "Room", "Nights", "Total");
        for (Booking b : bookings) {
            System.out.printf("%-10d %-22s %-10d %-10d Rs.%-10.2f%n",
                    b.getBookingId(), b.getCustomerName(), b.getRoomNumber(),
                    b.getNights(), b.getTotalAmount());
        }
    }

    private static boolean isRoomBooked(int roomNumber) {
        for (Booking b : bookings) {
            if (b.getRoomNumber() == roomNumber) {
                return true;
            }
        }
        return false;
    }

    private static Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static void loadBookings() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|", 5);
                if (p.length == 5) {
                    try {
                        Booking b = new Booking(
                                Integer.parseInt(p[0]), p[1],
                                Integer.parseInt(p[2]), Integer.parseInt(p[3]),
                                Double.parseDouble(p[4]));
                        bookings.add(b);
                        if (b.getBookingId() >= nextBookingId) {
                            nextBookingId = b.getBookingId() + 1;
                        }
                    } catch (NumberFormatException ignored) {
                        System.out.println("Skipped an invalid saved booking.");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load saved bookings.");
        }
    }

    private static void saveBookings() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : bookings) {
                out.println(b.getBookingId() + "|" + b.getCustomerName() + "|"
                        + b.getRoomNumber() + "|" + b.getNights() + "|"
                        + b.getTotalAmount());
            }
        } catch (IOException e) {
            System.out.println("Could not save bookings.");
        }
    }
}
