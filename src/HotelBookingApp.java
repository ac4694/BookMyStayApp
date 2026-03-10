import java.util.*;

/**
 * Book My Stay Application
 * UC5 - Booking Request Queue (FIFO)
 */

class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add request
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // View queued requests
    public void showRequests() {
        System.out.println("\nCurrent Booking Queue (FIFO)");
        System.out.println("--------------------------------");

        for (Reservation r : requestQueue) {
            r.display();
        }
    }
}

public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        Book My Stay App         ");
        System.out.println(" Hotel Booking Management System ");
        System.out.println("           Version 1.4           ");
        System.out.println("=================================");

        BookingRequestQueue queue = new BookingRequestQueue();

        // Guests submit booking requests
        queue.addRequest(new Reservation("Adharsh", "Single Room"));
        queue.addRequest(new Reservation("Dinesh", "Double Room"));
        queue.addRequest(new Reservation("Pradeep", "Suite Room"));
        queue.addRequest(new Reservation("Ramu", "Single Room"));

        // Show queue order
        queue.showRequests();

        System.out.println("\nRequests stored in arrival order.");
        System.out.println("No room allocation performed yet.");
    }
}