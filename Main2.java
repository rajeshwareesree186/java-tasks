
import java.util.*;

public class Main2 {
    public static void main(String[] args) {

        // Create HashMap
        HashMap<String, Integer> students = new HashMap<>();

        // Add student marks
        students.put("Rahul", 85);
        students.put("Priya", 92);
        students.put("Kiran", 35);
        students.put("Suresh", 75);
        students.put("Anu", 60);

        // Display all students
        System.out.println("Student Marks:");

        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }

        // Update marks
        String updateName = "Kiran";

        if (students.containsKey(updateName)) {
            students.put(updateName, 55);
            System.out.println("\nMarks Updated Successfully");
        }

        // Search marks using student name
        String searchName = "Priya";

        if (students.containsKey(searchName)) {
            System.out.println("\n" + searchName + " Marks: "
                    + students.get(searchName));
        } else {
            System.out.println("Student Not Found");
        }

        // Find student with highest marks
        String topStudent = "";
        int highestMarks = Integer.MIN_VALUE;

        for (String name : students.keySet()) {
            int marks = students.get(name);

            if (marks > highestMarks) {
                highestMarks = marks;
                topStudent = name;
            }
        }

        System.out.println("\nTop Student: " + topStudent);
        System.out.println("Highest Marks: " + highestMarks);

        // Calculate average marks
        int total = 0;

        for (int marks : students.values()) {
            total += marks;
        }

        double average = (double) total / students.size();

        System.out.println("\nAverage Marks: " + average);

        // Display passed students (pass marks = 40)
        System.out.println("\nPassed Students:");

        for (String name : students.keySet()) {
            if (students.get(name) >= 40) {
                System.out.println(name + " : " + students.get(name));
            }
        }
    }
}
