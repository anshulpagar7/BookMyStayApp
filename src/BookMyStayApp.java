import java.util.*;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 11: Concurrent Booking Simulation (Multithreading)
 *
 * @version 11.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Concurrent Booking Simulation\n");

        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        RoomAllocationService service = new RoomAllocationService();

        // Add booking requests
        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("Subha", "Double"));
        queue.addRequest(new Reservation("Vanmathi", "Suite"));
        queue.addRequest(new Reservation("Kural", "Single"));

        // Create threads
        Thread t1 = new Thread(new ConcurrentBookingProcessor(queue, inventory, service));
        Thread t2 = new Thread(new ConcurrentBookingProcessor(queue, inventory, service));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        // Show remaining inventory
        System.out.println("\nRemaining Inventory:");
        System.out.println("Single: " + inventory.rooms.get("Single"));
        System.out.println("Double: " + inventory.rooms.get("Double"));
        System.out.println("Suite: " + inventory.rooms.get("Suite"));
    }
}

// ================= UC11 =================

// Reservation

class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Inventory

class RoomInventory {

    Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Single", 2);
        rooms.put("Double", 1);
        rooms.put("Suite", 1);
    }
}

// Queue

class BookingRequestQueue {

    Queue<Reservation> queue = new LinkedList<>();

    public synchronized void addRequest(Reservation r) {
        queue.offer(r);
    }

    public synchronized Reservation getNextRequest() {
        return queue.poll();
    }

    public synchronized boolean hasRequests() {
        return !queue.isEmpty();
    }
}

// Allocation Service

class RoomAllocationService {

    public synchronized void allocateRoom(Reservation r, RoomInventory inventory) {

        if (inventory.rooms.get(r.roomType) > 0) {

            inventory.rooms.put(r.roomType,
                    inventory.rooms.get(r.roomType) - 1);

            System.out.println("Booking confirmed for Guest: "
                    + r.guestName + ", Room Type: " + r.roomType);

        } else {

            System.out.println("No rooms available for " + r.roomType);
        }
    }
}

// Thread Processor

class ConcurrentBookingProcessor implements Runnable {

    BookingRequestQueue queue;
    RoomInventory inventory;
    RoomAllocationService service;

    public ConcurrentBookingProcessor(BookingRequestQueue queue,
                                      RoomInventory inventory,
                                      RoomAllocationService service) {
        this.queue = queue;
        this.inventory = inventory;
        this.service = service;
    }

    @Override
    public void run() {

        while (true) {

            Reservation r;

            synchronized (queue) {
                if (!queue.hasRequests()) break;
                r = queue.getNextRequest();
            }

            if (r != null) {
                service.allocateRoom(r, inventory);
            }
        }
    }
}