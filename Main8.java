
import java.util.HashSet;

class Main8 {

    static HashSet<Integer> students = new HashSet<>();

    static void registerStudent(int id) {
        if (students.add(id)) {
            System.out.println("Student " + id + " registered successfully");
        } else {
            System.out.println("Student " + id + " already registered");
        }
    }

    static void checkRegistration(int id) {
        if (students.contains(id)) {
            System.out.println("Student " + id + " is registered");
        } else {
            System.out.println("Student " + id + " is not registered");
        }
    }

    static void cancelRegistration(int id) {
        if (students.remove(id)) {
            System.out.println("Registration cancelled for student " + id);
        } else {
            System.out.println("Student " + id + " not found");
        }
    }

    static void displayParticipants() {
        System.out.println("\nRegistered Student IDs:");

        if (students.isEmpty()) {
            System.out.println("No participants registered");
        } else {
            for (int id : students) {
                System.out.println(id);
            }
        }
    }

    static void totalParticipants() {
        System.out.println("Total Participants: " + students.size());
    }

    public static void main(String[] args) {

        registerStudent(101);
        registerStudent(102);
        registerStudent(103);
        registerStudent(104);

        // Trying duplicate registration
        registerStudent(101);

        // Check registration
        checkRegistration(102);
        checkRegistration(105);

        // Cancel registration
        cancelRegistration(103);

        // Display participants
        displayParticipants();

        // Total participants
        totalParticipants();
    }
}
