import java.util.*;

// Class to store patient details
class Patient {
    int id;
    String name;
    int age;
    String problemType;  // "Emergency" or "Normal"
    int severity;        // Used only for emergency patients

    Patient(int id, String name, int age, String problemType, int severity) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.problemType = problemType;
        this.severity = severity;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age +
               " | Type: " + problemType + 
               (problemType.equalsIgnoreCase("Emergency") ? " | Severity: " + severity : "");
    }
}

public class HospitalManagement {
    // Normal patients → FIFO Queue
    static Queue<Patient> normalQueue = new LinkedList<>();

    // Emergency patients → Priority Queue (based on severity or age)
    static PriorityQueue<Patient> emergencyQueue = new PriorityQueue<>(
        (p1, p2) -> p2.severity - p1.severity // Higher severity first
    );

    // Add a new patient
    static void addPatient(Patient p) {
        if (p.problemType.equalsIgnoreCase("Emergency")) {
            emergencyQueue.add(p);
            System.out.println("🚨 Emergency patient added: " + p.name);
        } else {
            normalQueue.add(p);
            System.out.println("🩺 Normal patient added: " + p.name);
        }
    }

    // Doctor attends patient
    static void attendPatient() {
        if (!emergencyQueue.isEmpty()) {
            Patient p = emergencyQueue.poll();
            System.out.println("✅ Doctor is attending Emergency patient: " + p.name);
        } else if (!normalQueue.isEmpty()) {
            Patient p = normalQueue.poll();
            System.out.println("✅ Doctor is attending Normal patient: " + p.name);
        } else {
            System.out.println("⚠️ No patients waiting.");
        }
    }

    // Display waiting patients
    static void showWaitingPatients() {
        System.out.println("\n🚨 Emergency Patients (Priority Queue):");
        if (emergencyQueue.isEmpty()) {
            System.out.println("None");
        } else {
            for (Patient p : emergencyQueue) {
                System.out.println(p);
            }
        }

        System.out.println("\n🩺 Normal Patients (Queue):");
        if (normalQueue.isEmpty()) {
            System.out.println("None");
        } else {
            for (Patient p : normalQueue) {
                System.out.println(p);
            }
        }
    }

    // Main menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Patient");
            System.out.println("2. Doctor Attend Next Patient");
            System.out.println("3. Show Waiting Patients");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Problem Type (Emergency/Normal): ");
                    String type = sc.nextLine();
                    int severity = 0;
                    if (type.equalsIgnoreCase("Emergency")) {
                        System.out.print("Enter Severity Level (1-10): ");
                        severity = sc.nextInt(); sc.nextLine();
                    }
                    addPatient(new Patient(id, name, age, type, severity));
                    break;

                case 2:
                    attendPatient();
                    break;

                case 3:
                    showWaitingPatients();
                    break;

                case 4:
                    System.out.println("👋 Exiting system. Stay healthy!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
