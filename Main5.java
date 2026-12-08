
import java.util.*;

class Patient {
    int id;
    String name;
    int priority;

    Patient(int id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Priority: " + priority);

        if (priority == 1) {
            System.out.println("Emergency: Critical");
        } else if (priority == 2) {
            System.out.println("Emergency: Serious");
        } else {
            System.out.println("Emergency: Normal");
        }

        System.out.println("----------------");
    }
}

public class Main5 {
    public static void main(String[] args) {

        // Create PriorityQueue
        PriorityQueue<Patient> patients =
            new PriorityQueue<>(
                Comparator.comparingInt(p -> p.priority)
            );

        // Add patients
        patients.add(new Patient(101, "Rahul", 3));
        patients.add(new Patient(102, "Priya", 1));
        patients.add(new Patient(103, "Kiran", 2));
        patients.add(new Patient(104, "Anu", 1));

        // Display next patient
        System.out.println("Next Patient to be Treated:");

        patients.peek().display();

        // Process patients according to priority
        System.out.println("\nPatient Treatment Order:");

        while (!patients.isEmpty()) {
            Patient p = patients.poll();

            System.out.println("Treating Patient:");
            p.display();
        }

        // Add new patient
        patients.add(new Patient(105, "Suresh", 2));

        // Display next patient
        System.out.println("New Patient Added");

        patients.peek().display();

        // Remove patient after treatment
        Patient treated = patients.poll();

        System.out.println("Patient Treated and Removed: "
                + treated.name);

        // Display remaining patients
        System.out.println("\nRemaining Patients:");

        for (Patient p : patients) {
            p.display();
        }
    }
}
