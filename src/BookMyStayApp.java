import java.util.*;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 6: Reservation Processing & Room Allocation
 *
 * @version 6.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Room Allocation Processing\n");

        // Inventory
        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Single", true));
        rooms.add(new Room(102, "Single", true));
        rooms.add(new Room(201, "Double", true));
        rooms.add(new Room(301, "Suite", true));

        // Booking Queue
        BookingRequestQueue queue = new BookingRequestQueue();

        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("Subha", "Single"));
        queue.addRequest(new Reservation("Vanmathi", "Suite"));

        // Allocation Service
        RoomAllocationService service = new RoomAllocationService();

        while (queue.hasRequests()) {
            Reservation r = queue.getNextRequest();
            service.allocateRoom(r, rooms);
        }
    }
}

// ================= UC6 =================
// Room Class

class Room {
    int roomId;
    String type;
    boolean isAvailable;

    public Room(int roomId, String type, boolean isAvailable) {
        this.roomId = roomId;
        this.type = type;
        this.isAvailable = isAvailable;
    }
}

// Reservation

class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Queue

class BookingRequestQueue {
    Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.offer(r);
    }

    public Reservation getNextRequest() {
        return queue.poll();
    }

    public boolean hasRequests() {
        return !queue.isEmpty();
    }
}

// Allocation Service

class RoomAllocationService {

    public void allocateRoom(Reservation r, ArrayList<Room> rooms) {

        for (Room room : rooms) {

            if (room.type.equals(r.roomType) && room.isAvailable) {

                room.isAvailable = false;

                System.out.println("Booking confirmed for Guest: "
                        + r.guestName + ", Room ID: " + room.roomId);

                return;
            }
        }

        System.out.println("No rooms available for " + r.roomType);
    }
}