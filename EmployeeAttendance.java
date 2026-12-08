
import java.util.LinkedList;

class EmployeeAttendance {

    static LinkedList<Integer> employees = new LinkedList<>();

    static void checkIn(int id) {
        if (!employees.contains(id)) {
            employees.add(id);
            System.out.println("Employee " + id + " checked in");
        } else {
            System.out.println("Employee already present");
        }
    }

    static void checkOut(int id) {
        if (employees.remove(Integer.valueOf(id))) {
            System.out.println("Employee " + id + " checked out");
        } else {
            System.out.println("Employee not found");
        }
    }

    static void searchEmployee(int id) {
        if (employees.contains(id)) {
            System.out.println("Employee " + id + " is present");
        } else {
            System.out.println("Employee " + id + " is not present");
        }
    }

    static void displayEmployees() {
        System.out.println("\nCurrently Present Employees:");

        if (employees.isEmpty()) {
            System.out.println("No employees present");
        } else {
            for (int id : employees) {
                System.out.println(id);
            }
        }
    }

    static void totalEmployees() {
        System.out.println("Total Employees Present: " + employees.size());
    }

    public static void main(String[] args) {

        checkIn(101);
        checkIn(102);
        checkIn(103);
        checkIn(104);

        displayEmployees();

        searchEmployee(102);
        searchEmployee(105);

        checkOut(103);

        displayEmployees();

        totalEmployees();
    }
}
