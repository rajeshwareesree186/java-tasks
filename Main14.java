
import java.sql.*;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String designation;
    private String department;
    private double salary;

    Employee(int id, String name, String designation,
             String department, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void display() {
        System.out.println(id + " " + name + " " +
                designation + " " + department + " " + salary);
    }
}

class DBConnection {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db",
                "root",
                "your_mysql_password"
        );
    }
}

class EmployeeDAO {

    public void insert(Employee e) throws SQLException {
        String sql = "INSERT INTO employees(employee_name, designation, department, salary) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getDesignation());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            System.out.println(ps.executeUpdate() > 0
                    ? "Employee inserted"
                    : "Insertion failed");
        }
    }

    public void displayAll() throws SQLException {
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );
                e.display();
            }
        }
    }

    public void search(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("employee_name"),
                            rs.getString("designation"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    ).display();
                } else {
                    System.out.println("Employee not found");
                }
            }
        }
    }

    public void updateSalary(int id, double salary) throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() > 0
                    ? "Salary updated"
                    : "Employee not found");
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0
                    ? "Employee deleted"
                    : "Employee not found");
        }
    }
}

class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws SQLException {
        if (e.getSalary() < 0) {
            System.out.println("Salary cannot be negative");
            return;
        }
        dao.insert(e);
    }

    public void showEmployees() throws SQLException {
        dao.displayAll();
    }

    public void findEmployee(int id) throws SQLException {
        dao.search(id);
    }

    public void changeSalary(int id, double salary) throws SQLException {
        if (salary < 0) {
            System.out.println("Invalid salary");
            return;
        }
        dao.updateSalary(id, salary);
    }

    public void removeEmployee(int id) throws SQLException {
        dao.delete(id);
    }
}

public class Main14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        try {
            while (true) {
                System.out.println("\n1. Insert Employee");
                System.out.println("2. Display Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Salary");
                System.out.println("5. Delete Employee");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Department: ");
                        String department = sc.nextLine();

                        System.out.print("Salary: ");
                        double salary = sc.nextDouble();

                        service.addEmployee(
                                new Employee(0, name, designation,
                                        department, salary));
                        break;

                    case 2:
                        service.showEmployees();
                        break;

                    case 3:
                        System.out.print("Employee ID: ");
                        service.findEmployee(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Employee ID: ");
                        int id = sc.nextInt();

                        System.out.print("New salary: ");
                        double newSalary = sc.nextDouble();

                        service.changeSalary(id, newSalary);
                        break;

                    case 5:
                        System.out.print("Employee ID: ");
                        service.removeEmployee(sc.nextInt());
                        break;

                    case 6:
                        System.out.println("Application closed");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
