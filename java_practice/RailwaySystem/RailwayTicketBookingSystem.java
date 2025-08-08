package RailwaySystem;
import java.util.ArrayList;
import java.util.Scanner;

class Ticket {
    private int ticketID;
    private String passengerName;
    private String trainName;
    private String destination;
    private String departureTime;

    public Ticket(int ticketID, String passengerName, String trainName, String destination, String departureTime) {
        this.ticketID = ticketID;
        this.passengerName = passengerName;
        this.trainName = trainName;
        this.destination = destination;
        this.departureTime = departureTime;
    }
    public int getTicketID() {
        return ticketID;
    }

    public void displayTicket() {
        System.out.println("\nTicket ID: " + ticketID);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Train Name: " + trainName);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
    }
}

class RailwaySystem {
    private ArrayList<Ticket> bookedTickets = new ArrayList<>();
    private int nextTicketID = 1;
    private Scanner scanner = new Scanner(System.in);

    public void bookTicket() {
        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = scanner.nextLine();

        System.out.print("Enter Destination: ");
        String destination = scanner.nextLine();

        System.out.print("Enter Departure Time (e.g., 10:30 AM): ");
        String departureTime = scanner.nextLine();

        Ticket ticket = new Ticket(nextTicketID, passengerName, trainName, destination, departureTime);
        bookedTickets.add(ticket);

        System.out.println("Ticket booked successfully! Your Ticket ID is: " + nextTicketID);
        nextTicketID++;
    }

    public void viewTickets() {
        if (bookedTickets.isEmpty()) {
            System.out.println("No tickets booked yet.");
            return;
        }

        System.out.println("\nBooked Tickets:");
        for (Ticket ticket : bookedTickets) {
            ticket.displayTicket();
        }
    }

    public void cancelTicket() {
        if (bookedTickets.isEmpty()) {
            System.out.println("No tickets to cancel.");
            return;
        }

        System.out.print("Enter Ticket ID to cancel: ");
        int ticketID = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        for (int i = 0; i < bookedTickets.size(); i++) {
            if (bookedTickets.get(i).getTicketID() == ticketID) {
                bookedTickets.remove(i);
                System.out.println("Ticket with ID " + ticketID + " has been canceled.");
                return;
            }
        }

        System.out.println("Ticket ID not found.");
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== Railway Ticket Booking System ===");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline

            switch (choice) {
                case 1:
                    bookTicket();
                    break;
                case 2:
                    viewTickets();
                    break;
                case 3:
                    cancelTicket();
                    break;
                case 4:
                    System.out.println("Thank you for using the Railway Ticket Booking System. Have a great day!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }

    public void start() {
        // Start the booking process by displaying the menu
        menu();
    }
}

public class RailwayTicketBookingSystem {
    public static void main(String[] args) {
        RailwaySystem railwaySystem = new RailwaySystem();
        // Initialize the railway system and start the booking process
        railwaySystem.start();
    }
}
