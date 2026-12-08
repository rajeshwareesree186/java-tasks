
import java.util.HashMap;
import java.util.Map;

class Main10 {

    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Salary: " + salary);
            System.out.println("--------------------");
        }
    }

    static HashMap<Integer, Employee> employees = new HashMap<>();

    static void addEmployee(int id, String name, double salary) {
        employees.put(id, new Employee(name, salary));
        System.out.println(name + " added successfully");
    }

    static void searchEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("\nEmployee ID: " + id);
            employees.get(id).display();
        } else {
            System.out.println("Employee not found");
        }
    }

    static void updateSalary(int id, double salary) {
        if (employees.containsKey(id)) {
            employees.get(id).salary = salary;
            System.out.println("Salary updated successfully");
        } else {
            System.out.println("Employee not found");
        }
    }

    static void removeEmployee(int id) {
        if (employees.remove(id) != null) {
            System.out.println("Employee " + id + " removed successfully");
        } else {
            System.out.println("Employee not found");
        }
    }

    static void displayAllEmployees() {
        System.out.println("\nAll Employees:");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey());
            entry.getValue().display();
        }
    }

    static void displayHighSalaryEmployees() {
        System.out.println("\nEmployees Earning Above 50000:");

        boolean found = false;

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            Employee e = entry.getValue();

            if (e.salary > 50000) {
                System.out.println("Employee ID: " + entry.getKey());
                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found");
        }
    }

    public static void main(String[] args) {

        addEmployee(101, "Rahul", 45000);
        addEmployee(102, "Priya", 60000);
        addEmployee(103, "Arjun", 75000);
        addEmployee(104, "Sneha", 40000);

        // Search employee
        searchEmployee(102);

        // Update salary
        updateSalary(101, 55000);

        // Remove employee
        removeEmployee(104);

        // Display all employees
        displayAllEmployees();

        // Display employees earning above 50000
        displayHighSalaryEmployees();
    }
}
