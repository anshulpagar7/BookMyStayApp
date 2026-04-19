import java.io.*;
import java.util.*;

/**
 * ================================================================
 * MAIN CLASS - BookMyStayApp
 * ================================================================
 *
 * Use Case 12: Data Persistence & System Recovery
 *
 * @version 12.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("System Recovery\n");

        String filePath = "inventory.txt";

        RoomInventory inventory = new RoomInventory();
        FilePersistenceService service = new FilePersistenceService();

        // Load previous inventory
        service.loadInventory(inventory, filePath);

        System.out.println("\nCurrent Inventory:");
        for (String key : inventory.rooms.keySet()) {
            System.out.println(key + ": " + inventory.rooms.get(key));
        }

        // Save current inventory
        service.saveInventory(inventory, filePath);
    }
}

// ================= UC12 =================

// Inventory

class RoomInventory {

    Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Single", 5);
        rooms.put("Double", 3);
        rooms.put("Suite", 2);
    }
}

// Persistence Service

class FilePersistenceService {

    public void saveInventory(RoomInventory inventory, String filePath) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {

            for (Map.Entry<String, Integer> entry : inventory.rooms.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }

            System.out.println("\nInventory saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving inventory.");
        }
    }

    public void loadInventory(RoomInventory inventory, String filePath) {

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("No previous data found. Starting fresh.");
            return;
        }

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("=");

                if (parts.length == 2) {
                    inventory.rooms.put(parts[0], Integer.parseInt(parts[1]));
                }
            }

            System.out.println("Inventory loaded successfully.");

        } catch (Exception e) {
            System.out.println("Error loading inventory.");
        }
    }
}