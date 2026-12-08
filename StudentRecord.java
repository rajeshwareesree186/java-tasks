
import java.util.*;

public class StudentRecord {

    static class Student {
        int id;
        String name;
        String department;
        int marks;

        Student(int id, String name, String department, int marks) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.marks = marks;
        }

        void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);
            System.out.println("Marks: " + marks);
            System.out.println("----------------");
        }
    }

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Student> students = new ArrayList<>();

        // Add multiple students
        students.add(new Student(101, "Rahul", "CSE", 85));
        students.add(new Student(102, "Priya", "ECE", 92));
        students.add(new Student(103, "Kiran", "CSE", 65));
        students.add(new Student(104, "Anu", "IT", 78));

        // Display all students
        System.out.println("All Students:");

        for (Student s : students) {
            s.display();
        }

        // Search student using ID
        int searchId = 102;
        boolean found = false;

        for (Student s : students) {
            if (s.id == searchId) {
                System.out.println("Student Found:");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found");
        }

        // Update student marks
        int updateId = 103;
        found = false;

        for (Student s : students) {
            if (s.id == updateId) {
                s.marks = 88;
                System.out.println("Marks Updated Successfully");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found");
        }

        // Delete student record
        int deleteId = 104;
        found = false;

        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();

            if (s.id == deleteId) {
                it.remove();
                System.out.println("Student Deleted Successfully");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found");
        }

        // Display students who scored above 80
        System.out.println("\nStudents Scored Above 80:");

        for (Student s : students) {
            if (s.marks > 80) {
                s.display();
            }
        }

        // Display final student records
        System.out.println("Final Student Records:");

        for (Student s : students) {
            s.display();
        }
    }
}
