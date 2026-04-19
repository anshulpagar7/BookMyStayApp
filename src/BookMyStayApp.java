/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 2: Room Initialization and Display
 *
 * @version 2.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to the Hotel Booking Management System");
        System.out.println("System initialized successfully.");

        // Room Initialization
        Room r1 = new Room(101, "Single", 1000, true);
        Room r2 = new Room(102, "Double", 2000, true);

        // Display Rooms
        r1.displayRoom();
        r2.displayRoom();
    }
}

// ================= UC2 =================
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