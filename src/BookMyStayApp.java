import java.util.ArrayList;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 3: Room Inventory Management using ArrayList
 *
 * @version 3.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to the Hotel Booking Management System");
        System.out.println("System initialized successfully.\n");

        // Inventory creation
        ArrayList<Room> rooms = new ArrayList<>();

        // Adding rooms
        rooms.add(new Room(101, "Single", 1000, true));
        rooms.add(new Room(102, "Double", 2000, true));
        rooms.add(new Room(103, "Suite", 3500, false));

        // Display all rooms
        System.out.println("Room Inventory:");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }
}

// ================= UC3 =================
// Room Class

class Room {
    int roomId;
    String type;
    double price;
    boolean isAvailable;

    public Room(int roomId, String type, double price, boolean isAvailable) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public void displayRoom() {
        System.out.println("Room ID: " + roomId +
                ", Type: " + type +
                ", Price: " + price +
                ", Available: " + isAvailable);
    }
}