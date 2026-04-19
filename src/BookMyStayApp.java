import java.util.*;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 10: Booking Cancellation & Inventory Rollback
 *
 * @version 10.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Booking Cancellation\n");

        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService();

        // Simulate booking
        service.registerBooking("Single-1", "Single");

        // Cancel booking
        service.cancelBooking("Single-1", inventory);

        // Show rollback history
        service.showRollbackHistory();

        // Show updated inventory
        System.out.println("\nUpdated Inventory:");
        System.out.println("Single Rooms: " + inventory.rooms.get("Single"));
    }
}

// ================= UC10 =================

// Inventory

class RoomInventory {

    Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Single", 2);
        rooms.put("Double", 2);
        rooms.put("Suite", 1);
    }
}

// Cancellation Service

class CancellationService {

    Stack<String> rollbackStack = new Stack<>();
    Map<String, String> bookingMap = new HashMap<>();

    public void registerBooking(String reservationId, String roomType) {
        bookingMap.put(reservationId, roomType);
    }

    public void cancelBooking(String reservationId, RoomInventory inventory) {

        if (!bookingMap.containsKey(reservationId)) {
            System.out.println("Invalid reservation ID.");
            return;
        }

        String type = bookingMap.get(reservationId);

        // rollback using stack
        rollbackStack.push(reservationId);

        // restore inventory
        inventory.rooms.put(type, inventory.rooms.get(type) + 1);

        System.out.println("Booking cancelled successfully for: " + reservationId);
    }

    public void showRollbackHistory() {

        System.out.println("\nRollback History (Most Recent First):");

        while (!rollbackStack.isEmpty()) {
            System.out.println(rollbackStack.pop());
        }
    }
}