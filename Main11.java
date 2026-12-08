
import java.sql.*;
import java.util.Scanner;

public class Main11 {

    static String username = "root";
    static String password = "your_mysql_password";

    static Scanner sc = new Scanner(System.in);

    static Connection getConnection(String database) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/" + database;
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== JDBC OPERATIONS =====");
            System.out.println("1. Insert 5 Student Records");
            System.out.println("2. Display All Employee Records");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Product Record");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertStudents();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateSalary();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 6:
                    System.out.println("Program Ended!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Task 1: Insert Student Records

    static void insertStudents() {

        String sql = "INSERT INTO students (student_name, email, department, marks) VALUES (?, ?, ?, ?)";

        try (
            Connection con = getConnection("student_db");
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            for (int i = 1; i <= 5; i++) {

                sc.nextLine();

                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Inserted Successfully!");
                } else {
                    System.out.println("Insertion Failed!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Task 2: Display All Employee Records

    static void displayEmployees() {

        String sql = "SELECT * FROM employees";

        try (
            Connection con = getConnection("company_db");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            System.out.println("\nEmployee Records");

            while (rs.next()) {

                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Task 3: Search Student by ID

    static void searchStudent() {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (
            Connection con = getConnection("student_db");
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nStudent Found!");
                    System.out.println("ID: " + rs.getInt("student_id"));
                    System.out.println("Name: " + rs.getString("student_name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Department: " + rs.getString("department"));
                    System.out.println("Marks: " + rs.getDouble("marks"));

                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Task 4: Update Employee Salary

    static void updateSalary() {

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (
            Connection con = getConnection("company_db");
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Updated Successfully!");
                System.out.println("Affected Rows: " + rows);
            } else {
                System.out.println("Employee Not Found!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Task 5: Delete Product Record

    static void deleteProduct() {

        String deleteSql = "DELETE FROM products WHERE product_id = ?";
        String selectSql = "SELECT * FROM products";

        try (
            Connection con = getConnection("inventory_db");
            PreparedStatement ps = con.prepareStatement(deleteSql)
        ) {
            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

            System.out.println("Affected Rows: " + rows);

            try (
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(selectSql)
            ) {
                System.out.println("\nRemaining Product Records:");

                while (rs.next()) {

                    System.out.println("----------------------");
                    System.out.println("ID: " + rs.getInt("product_id"));
                    System.out.println("Name: " + rs.getString("product_name"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
