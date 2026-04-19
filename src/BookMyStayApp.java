import java.util.*;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 9: Validation & Exception Handling
 *
 * @version 9.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Booking Validation\n");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter guest name: ");
        String name = sc.nextLine();

        System.out.print("Enter room type (Single/Double/Suite): ");
        String type = sc.nextLine();

        RoomInventory inventory = new RoomInventory();
        ReservationValidator validator = new ReservationValidator();

        try {

            validator.validate(name, type, inventory);

            System.out.println("Booking request added successfully.");

        } catch (InvalidBookingException e) {

            System.out.println("Booking failed: " + e.getMessage());

        }

        sc.close();
    }
}

// ================= UC9 =================
// Custom Exception

class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}

// Validator

class ReservationValidator {

    public void validate(String name, String type, RoomInventory inventory)
            throws InvalidBookingException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }

        if (type == null || type.trim().isEmpty()) {
            throw new InvalidBookingException("Room type cannot be empty.");
        }

        if (!inventory.rooms.containsKey(type)) {
            throw new InvalidBookingException("Invalid room type selected.");
        }

        if (inventory.rooms.get(type) <= 0) {
            throw new InvalidBookingException("No rooms available.");
        }
    }
}

// Inventory

class RoomInventory {

    Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Single", 2);
        rooms.put("Double", 2);
        rooms.put("Suite", 1);
    }
}