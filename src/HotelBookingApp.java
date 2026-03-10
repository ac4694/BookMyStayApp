import java.util.HashMap;
import java.util.Map;



class Room {

    String type;
    int beds;
    double price;

    public Room(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    public void displayDetails(int availability) {
        System.out.println("Room Type : " + type);
        System.out.println("Beds      : " + beds);
        System.out.println("Price     : $" + price);
        System.out.println("Available : " + availability);
        System.out.println("----------------------------------");
    }
}

class RoomInventory {

    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllInventory() {
        return inventory;
    }
}

class SearchService {

    private RoomInventory inventory;
    private Map<String, Room> rooms;

    public SearchService(RoomInventory inventory, Map<String, Room> rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    public void showAvailableRooms() {

        System.out.println("\nAvailable Rooms for Booking");
        System.out.println("================================");

        for (String type : inventory.getAllInventory().keySet()) {

            int available = inventory.getAvailability(type);

            if (available > 0) {
                Room room = rooms.get(type);
                room.displayDetails(available);
            }
        }
    }
}

public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        Book My Stay App         ");
        System.out.println(" Hotel Booking Management System ");
        System.out.println("           Version 1.3           ");
        System.out.println("=================================");

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Room domain objects
        Map<String, Room> rooms = new HashMap<>();
        rooms.put("Single Room", new Room("Single Room", 1, 80));
        rooms.put("Double Room", new Room("Double Room", 2, 120));
        rooms.put("Suite Room", new Room("Suite Room", 3, 250));

        // Guest search service
        SearchService searchService = new SearchService(inventory, rooms);

        // Guest searches for rooms
        searchService.showAvailableRooms();

        System.out.println("\nSearch completed. No inventory modified.");
    }
}