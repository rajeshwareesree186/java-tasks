
import java.util.*;

public class Main3 {
    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        // Add student registrations
        students.put(101, "Rahul");
        students.put(102, "Priya");
        students.put(103, "Kiran");
        students.put(104, "Suresh");

        // Display registration order
        System.out.println("Student Registration Order:");

        for (Integer id : students.keySet()) {
            System.out.println(id + " : " + students.get(id));
        }

        // Remove cancelled registration
        int cancelId = 103;

        if (students.containsKey(cancelId)) {
            students.remove(cancelId);
            System.out.println("\nRegistration Cancelled Successfully");
        } else {
            System.out.println("\nStudent Not Found");
        }

        // Search student using ID
        int searchId = 102;

        if (students.containsKey(searchId)) {
            System.out.println("\nStudent Found:");
            System.out.println("ID: " + searchId);
            System.out.println("Name: " + students.get(searchId));
        } else {
            System.out.println("\nStudent Not Found");
        }

        // Add new registration
        students.put(105, "Anu");

        // Display final registration order
        System.out.println("\nFinal Registration Order:");

        for (Integer id : students.keySet()) {
            System.out.println(id + " : " + students.get(id));
        }
    }
}
