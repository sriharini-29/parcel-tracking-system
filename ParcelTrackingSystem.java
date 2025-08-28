import java.util.HashMap;
import java.util.Scanner;

public class ParcelTrackingSystem {
    
    private static HashMap<String, Parcel> parcels = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Main loop
        while (true) {
            // Welcome screen
            System.out.println("==========================================");
            System.out.println("    Welcome to the Parcel Tracking System");
            System.out.println("==========================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter your choic…
[11:25 am, 23/11/2024] sri🌟: import java.util.HashMap;
import java.util.Scanner;

public class ParcelTrackingSystem {
    
    private static HashMap<String, Parcel> parcels = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Main loop
        while (true) {
            // Welcome screen
            System.out.println("==========================================");
            System.out.println("    Welcome to the Parcel Tracking System");
            System.out.println("==========================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    customerMenu(scanner);
                    break;
                case 2:
                    adminMenu(scanner);
                    break;
                case 3:
                    System.out.println("Thank you for using the Parcel Tracking System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Customer menu
    private static void customerMenu(Scanner scanner) {
        int choice;
        while (true) {
            System.out.println("==========================================");
            System.out.println("            Customer Menu");
            System.out.println("==========================================");
            System.out.println("1. Register Parcel");
            System.out.println("2. Track Parcel");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    registerParcel(scanner);
                    break;
                case 2:
                    trackParcel(scanner);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Admin menu
    private static void adminMenu(Scanner scanner) {
        int choice;
        while (true) {
            System.out.println("==========================================");
            System.out.println("             Admin Menu");
            System.out.println("==========================================");
            System.out.println("1. View All Parcels");
            System.out.println("2. Update Parcel Status");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    viewAllParcels();
                    break;
                case 2:
                    updateParcelStatus(scanner);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Register a new parcel
    private static void registerParcel(Scanner scanner) {
        System.out.print("Enter Tracking ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Sender Name: ");
        String sender = scanner.nextLine();
        System.out.print("Enter Receiver Name: ");
        String receiver = scanner.nextLine();
        System.out.print("Enter Source Location: ");
        String source = scanner.nextLine();
        System.out.print("Enter Destination Location: ");
        String destination = scanner.nextLine();
        System.out.print("Enter Current Status: ");
        String status = scanner.nextLine();

        // Create new parcel object and add to the parcels map
        Parcel parcel = new Parcel(id, sender, receiver, source, destination, status);
        parcels.put(id, parcel);
        System.out.println("Parcel Registered Successfully!");
        System.out.println("Your Tracking ID: " + id);
    }

    // Track an existing parcel by Tracking ID
    private static void trackParcel(Scanner scanner) {
        System.out.print("Enter Tracking ID: ");
        String id = scanner.nextLine();
        Parcel parcel = parcels.get(id);
        if (parcel != null) {
            System.out.println("Parcel Details:");
            System.out.println(parcel);
        } else {
            System.out.println("No parcel found with this ID.");
        }
    }

    // View all registered parcels (Admin)
    private static void viewAllParcels() {
        if (parcels.isEmpty()) {
            System.out.println("No parcels registered.");
        } else {
            System.out.println("==========================================");
            System.out.println("         All Registered Parcels");
            System.out.println("==========================================");
            for (Parcel parcel : parcels.values()) {
                System.out.println(parcel);
            }
        }
    }

    // Admin can update the status of a parcel
    private static void updateParcelStatus(Scanner scanner) {
        System.out.print("Enter Tracking ID: ");
        String id = scanner.nextLine();
        Parcel parcel = parcels.get(id);
        if (parcel != null) {
            System.out.print("Enter New Status (e.g., In Transit, Delivered): ");
            String status = scanner.nextLine();
            parcel.setStatus(status);
            System.out.println("Parcel Status Updated Successfully!");
        } else {
            System.out.println("No parcel found with this ID.");
        }
    }
}

// Parcel class to store details of each parcel
class Parcel {
    private String trackingId;
    private String sender;
    private String receiver;
    private String source;
    private String destination;
    private String status;

    public Parcel(String trackingId, String sender, String receiver, String source, String destination, String status) {
        this.trackingId = trackingId;
        this.sender = sender;
        this.receiver = receiver;
        this.source = source;
        this.destination = destination;
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Tracking ID: " + trackingId +
                ", Sender: " + sender +
                ", Receiver: " + receiver +
                ", Source: " + source +
                ", Destination: " + destination +
                ", Status: " + status;
    }
}