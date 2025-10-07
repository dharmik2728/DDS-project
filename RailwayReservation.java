import java.util.*;

class Passenger {
    String name;
    int age;
    String gender;
    int trainNo;
    String seatPref;

    Passenger(String name, int age, String gender, int trainNo, String seatPref) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.trainNo = trainNo;
        this.seatPref = seatPref;
    }

    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Gender: " + gender + 
               ", Train No: " + trainNo + ", Seat Pref: " + seatPref;
    }
}

public class RailwayReservation {
    private static final int MAX_SEATS = 5;  // Total available seats
    private LinkedList<Passenger> bookedList = new LinkedList<>();
    private Queue<Passenger> waitingQueue = new LinkedList<>();

    // Add passenger
    public void addPassenger(String name, int age, String gender, int trainNo, String seatPref) {
        Passenger p = new Passenger(name, age, gender, trainNo, seatPref);
        if (bookedList.size() < MAX_SEATS) {
            bookedList.add(p);
            System.out.println("✅ Ticket booked successfully for " + name);
        } else {
            waitingQueue.add(p);
            System.out.println("⚠️ No seats available. " + name + " added to waiting list.");
        }
    }

    // Cancel ticket
    public void cancelTicket(String name) {
        boolean found = false;

        // Search in booked list
        Iterator<Passenger> iterator = bookedList.iterator();
        while (iterator.hasNext()) {
            Passenger p = iterator.next();
            if (p.name.equalsIgnoreCase(name)) {
                iterator.remove();
                found = true;
                System.out.println("❌ Ticket cancelled for " + name);

                // If waiting list not empty, assign seat to next waiting passenger
                if (!waitingQueue.isEmpty()) {
                    Passenger next = waitingQueue.poll();
                    bookedList.add(next);
                    System.out.println("✅ Seat assigned to waiting passenger: " + next.name);
                }
                break;
            }
        }

        if (!found) {
            System.out.println("⚠️ Passenger not found in booked list.");
        }
    }

    // Display booked tickets
    public void displayBookedTickets() {
        System.out.println("\n📋 Booked Tickets:");
        if (bookedList.isEmpty()) {
            System.out.println("No booked tickets.");
        } else {
            for (Passenger p : bookedList) {
                System.out.println(p);
            }
        }
    }

    // Display waiting list
    public void displayWaitingList() {
        System.out.println("\n🕒 Waiting List:");
        if (waitingQueue.isEmpty()) {
            System.out.println("No passengers in waiting list.");
        } else {
            for (Passenger p : waitingQueue) {
                System.out.println(p);
            }
        }
    }

    // Menu
    public static void main(String[] args) {
        RailwayReservation system = new RailwayReservation();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");
            System.out.println("1. Add Passenger");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Display Booked Tickets");
            System.out.println("4. Display Waiting List");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Train No: ");
                    int trainNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Seat Preference: ");
                    String seatPref = sc.nextLine();
                    system.addPassenger(name, age, gender, trainNo, seatPref);
                    break;

                case 2:
                    System.out.print("Enter Passenger Name to Cancel: ");
                    String cancelName = sc.nextLine();
                    system.cancelTicket(cancelName);
                    break;

                case 3:
                    system.displayBookedTickets();
                    break;

                case 4:
                    system.displayWaitingList();
                    break;

                case 5:
                    System.out.println("🚉 Exiting system. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
