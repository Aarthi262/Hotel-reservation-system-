import java.util.ArrayList;
import java.util.Scanner;

// Room Class
class Room {
    int roomNumber;
    String roomType;
    double price;
    boolean isBooked;

    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isBooked = false;
    }
}

// Customer Class
class Customer {
    String name;
    String phone;
    String idProof;

    Customer(String name, String phone, String idProof) {
        this.name = name;
        this.phone = phone;
        this.idProof = idProof;
    }
}

// Booking Class
class Booking {
    Room room;
    Customer customer;
    int days;
    double totalAmount;

    Booking(Room room, Customer customer, int days) {
        this.room = room;
        this.customer = customer;
        this.days = days;
        this.totalAmount = room.price * days;
    }
}

// Main Class
public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Adding Sample Room Data
        rooms.add(new Room(101, "Single", 1200));
        rooms.add(new Room(102, "Single", 1200));
        rooms.add(new Room(201, "Double", 2000));
        rooms.add(new Room(202, "Double", 2000));
        rooms.add(new Room(301, "Deluxe", 3500));
        rooms.add(new Room(302, "Deluxe", 3500));

        int choice;

        do {
            System.out.println("\n========== HOTEL RESERVATION SYSTEM ==========");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    cancelBooking();
                    break;
                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    // View Available Rooms
    static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;

        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println("Room No: " + room.roomNumber +
                        " | Type: " + room.roomType +
                        " | Price per day: ₹" + room.price);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms available!");
        }
    }

    // Book Room
    static void bookRoom() {
        System.out.print("\nEnter Room Number to Book: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.roomNumber == roomNo && !room.isBooked) {

                sc.nextLine(); // clear buffer
                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Phone Number: ");
                String phone = sc.nextLine();

                System.out.print("Enter ID Proof: ");
                String id = sc.nextLine();

                System.out.print("Enter Number of Days: ");
                int days = sc.nextInt();

                Customer customer = new Customer(name, phone, id);
                Booking booking = new Booking(room, customer, days);

                room.isBooked = true;
                bookings.add(booking);

                System.out.println("\n✅ Room Booked Successfully!");
                System.out.println("Total Amount: ₹" + booking.totalAmount);
                return;
            }
        }
        System.out.println("❌ Room not available or invalid room number.");
    }

    // View All Bookings
    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found!");
            return;
        }

        System.out.println("\n--- Booking Details ---");
        for (Booking b : bookings) {
            System.out.println("--------------------------------");
            System.out.println("Room No: " + b.room.roomNumber);
            System.out.println("Room Type: " + b.room.roomType);
            System.out.println("Customer Name: " + b.customer.name);
            System.out.println("Phone: " + b.customer.phone);
            System.out.println("Days: " + b.days);
            System.out.println("Total Amount: ₹" + b.totalAmount);
        }
    }

    // Cancel Booking
    static void cancelBooking() {
        System.out.print("\nEnter Room Number to Cancel Booking: ");
        int roomNo = sc.nextInt();

        for (Booking b : bookings) {
            if (b.room.roomNumber == roomNo) {
                b.room.isBooked = false;
                bookings.remove(b);
                System.out.println("✅ Booking Cancelled Successfully!");
                return;
            }
        }
        System.out.println("❌ Booking not found!");
    }
}