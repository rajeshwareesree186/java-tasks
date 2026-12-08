
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class Main13 {

    static Scanner sc = new Scanner(System.in);
    static String username = "root";
    static String password = "your_mysql_password";

    static Connection connect(String db) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/" + db;
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== JDBC ADVANCED OPERATIONS =====");
            System.out.println("11. Employee Department Filtering");
            System.out.println("12. Student Performance Analysis");
            System.out.println("13. Product Inventory Analysis");
            System.out.println("14. JDBC Batch Insertion");
            System.out.println("15. JDBC Transaction Management");
            System.out.println("16. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 11:
                    employeeMenu();
                    break;
                case 12:
                    studentAnalysis();
                    break;
                case 13:
                    productMenu();
                    break;
                case 14:
                    batchInsertEmployees();
                    break;
                case 15:
                    transferMoney();
                    break;
                case 16:
                    System.out.println("Program ended!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // TASK 11: EMPLOYEE DEPARTMENT FILTERING

    static void employeeMenu() {

        while (true) {
            System.out.println("\n===== EMPLOYEE FILTERING =====");
            System.out.println("1. Employees by Department");
            System.out.println("2. Salary Above 40000");
            System.out.println("3. Salary Between 30000 and 60000");
            System.out.println("4. Sort Employees by Salary");
            System.out.println("5. Top 5 Highest-Paid Employees");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    employeesByDepartment();
                    break;
                case 2:
                    employeesAboveSalary();
                    break;
                case 3:
                    employeesBetweenSalary();
                    break;
                case 4:
                    displayEmployees(
                        "SELECT * FROM employees ORDER BY salary"
                    );
                    break;
                case 5:
                    displayEmployees(
                        "SELECT * FROM employees ORDER BY salary DESC LIMIT 5"
                    );
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void employeesByDepartment() {

        String sql = "SELECT * FROM employees WHERE department = ?";

        try (Connection con = connect("company_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter department: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                printEmployees(rs);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void employeesAboveSalary() {

        String sql = "SELECT * FROM employees WHERE salary > ?";

        try (Connection con = connect("company_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, 40000);

            try (ResultSet rs = ps.executeQuery()) {
                printEmployees(rs);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void employeesBetweenSalary() {

        String sql = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";

        try (Connection con = connect("company_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, 30000);
            ps.setDouble(2, 60000);

            try (ResultSet rs = ps.executeQuery()) {
                printEmployees(rs);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayEmployees(String sql) {

        try (Connection con = connect("company_db");
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            printEmployees(rs);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void printEmployees(ResultSet rs) throws SQLException {

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        }

        if (!found) {
            System.out.println("No employee records found!");
        }
    }

    // TASK 12: STUDENT PERFORMANCE ANALYSIS

    static void studentAnalysis() {

        String url = "student_db";

        try (Connection con = connect(url);
             Statement st = con.createStatement()) {

            // Total number of students
            String sql1 = "SELECT COUNT(*) FROM students";

            try (ResultSet rs = st.executeQuery(sql1)) {
                if (rs.next()) {
                    System.out.println(
                        "Total Students: " + rs.getInt(1)
                    );
                }
            }

            // Average marks
            String sql2 = "SELECT AVG(marks) FROM students";

            try (ResultSet rs = st.executeQuery(sql2)) {
                if (rs.next()) {
                    System.out.println(
                        "Average Marks: " + rs.getDouble(1)
                    );
                }
            }

            // Highest and lowest marks
            String sql3 = "SELECT MAX(marks), MIN(marks) FROM students";

            try (ResultSet rs = st.executeQuery(sql3)) {
                if (rs.next()) {
                    System.out.println(
                        "Highest Marks: " + rs.getDouble(1)
                    );
                    System.out.println(
                        "Lowest Marks: " + rs.getDouble(2)
                    );
                }
            }

            // Students who scored above average
            String sql4 =
                "SELECT * FROM students WHERE marks > " +
                "(SELECT AVG(marks) FROM students)";

            System.out.println("\nStudents Above Average:");

            try (ResultSet rs = st.executeQuery(sql4)) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("student_id") + " - " +
                        rs.getString("student_name") + " - " +
                        rs.getDouble("marks")
                    );
                }
            }

            // Department-wise student count
            String sql5 =
                "SELECT department, COUNT(*) AS total " +
                "FROM students GROUP BY department";

            System.out.println("\nDepartment-wise Student Count:");

            try (ResultSet rs = st.executeQuery(sql5)) {
                while (rs.next()) {
                    System.out.println(
                        rs.getString("department") + " : " +
                        rs.getInt("total")
                    );
                }
            }

            // Department-wise average marks
            String sql6 =
                "SELECT department, AVG(marks) AS average " +
                "FROM students GROUP BY department";

            System.out.println("\nDepartment-wise Average Marks:");

            try (ResultSet rs = st.executeQuery(sql6)) {
                while (rs.next()) {
                    System.out.println(
                        rs.getString("department") + " : " +
                        rs.getDouble("average")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 13: PRODUCT INVENTORY ANALYSIS

    static void productMenu() {

        while (true) {
            System.out.println("\n===== PRODUCT INVENTORY =====");
            System.out.println("1. Products with Quantity Below 10");
            System.out.println("2. Total Inventory Value");
            System.out.println("3. Products by Category");
            System.out.println("4. Most Expensive Product");
            System.out.println("5. Sort Products by Price");
            System.out.println("6. Add New Stock");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    displayProducts(
                        "SELECT * FROM products WHERE quantity < 10"
                    );
                    break;
                case 2:
                    inventoryValue();
                    break;
                case 3:
                    productsByCategory();
                    break;
                case 4:
                    displayProducts(
                        "SELECT * FROM products ORDER BY price DESC LIMIT 1"
                    );
                    break;
                case 5:
                    displayProducts(
                        "SELECT * FROM products ORDER BY price"
                    );
                    break;
                case 6:
                    updateStock();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void displayProducts(String sql) {

        try (Connection con = connect("inventory_db");
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("\nProduct ID: " + rs.getInt("product_id"));
                System.out.println("Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No products found!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void inventoryValue() {

        String sql = "SELECT SUM(price * quantity) AS total_value FROM products";

        try (Connection con = connect("inventory_db");
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println(
                    "Total Inventory Value: " +
                    rs.getDouble("total_value")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void productsByCategory() {

        String sql = "SELECT * FROM products WHERE category = ?";

        try (Connection con = connect("inventory_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter category: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                        rs.getInt("product_id") + " - " +
                        rs.getString("product_name") + " - " +
                        rs.getDouble("price")
                    );
                }

                if (!found) {
                    System.out.println("No products in this category!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateStock() {

        String sql =
            "UPDATE products SET quantity = quantity + ? WHERE product_id = ?";

        try (Connection con = connect("inventory_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter received stock quantity: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Stock quantity must be positive!");
                return;
            }

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ?
                "Stock updated successfully!" : "Product not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 14: JDBC BATCH INSERTION

    static void batchInsertEmployees() {

        String sql =
            "INSERT INTO employees " +
            "(employee_name, designation, department, salary) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = connect("company_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 10; i++) {

                sc.nextLine();

                System.out.println("\nEnter Employee " + i + " Details");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Designation: ");
                String designation = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                ps.addBatch();
            }

            int[] results = ps.executeBatch();

            int success = 0;

            for (int result : results) {
                if (result == Statement.EXECUTE_FAILED) {
                    continue;
                }

                success++;
            }

            System.out.println(
                "Successfully processed records: " + success
            );

        } catch (BatchUpdateException e) {

            int success = 0;
            int[] results = e.getUpdateCounts();

            for (int result : results) {
                if (result != Statement.EXECUTE_FAILED) {
                    success++;
                }
            }

            System.out.println("Batch execution failed!");
            System.out.println(
                "Successfully processed records: " + success
            );
            System.out.println("Error: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 15: JDBC TRANSACTION MANAGEMENT

    static void transferMoney() {

        String senderSql =
            "SELECT balance FROM accounts WHERE account_number = ? FOR UPDATE";

        String receiverSql =
            "SELECT account_id FROM accounts WHERE account_number = ? FOR UPDATE";

        String deductSql =
            "UPDATE accounts SET balance = balance - ? " +
            "WHERE account_number = ? AND balance >= ?";

        String depositSql =
            "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        Connection con = null;

        try {
            con = connect("bank_db");

            // Start transaction
            con.setAutoCommit(false);

            sc.nextLine();

            System.out.print("Enter sender account number: ");
            String sender = sc.nextLine();

            System.out.print("Enter receiver account number: ");
            String receiver = sc.nextLine();

            System.out.print("Enter transfer amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            if (sender.equals(receiver)) {
                System.out.println("Sender and receiver must be different!");
                con.rollback();
                return;
            }

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Transfer amount must be positive!");
                con.rollback();
                return;
            }

            // Check sender account and balance
            BigDecimal balance;

            try (PreparedStatement ps = con.prepareStatement(senderSql)) {

                ps.setString(1, sender);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Sender account not found!");
                    }

                    balance = rs.getBigDecimal("balance");
                }
            }

            // Check receiver account
            try (PreparedStatement ps = con.prepareStatement(receiverSql)) {

                ps.setString(1, receiver);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Receiver account not found!");
                    }
                }
            }

            // Check available balance
            if (balance.compareTo(amount) < 0) {
                throw new SQLException("Insufficient balance!");
            }

            // Deduct money from sender
            try (PreparedStatement ps = con.prepareStatement(deductSql)) {

                ps.setBigDecimal(1, amount);
                ps.setString(2, sender);
                ps.setBigDecimal(3, amount);

                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new SQLException("Sender balance update failed!");
                }
            }

            // Add money to receiver
            try (PreparedStatement ps = con.prepareStatement(depositSql)) {

                ps.setBigDecimal(1, amount);
                ps.setString(2, receiver);

                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new SQLException("Receiver balance update failed!");
                }
            }

            // Both operations succeeded
            con.commit();

            System.out.println("Money transferred successfully!");
            System.out.println("Transferred Amount: " + amount);

        } catch (Exception e) {

            if (con != null) {
                try {
                    con.rollback();
                    System.out.println("Transaction rolled back!");
                } catch (SQLException ex) {
                    System.out.println("Rollback failed: " + ex.getMessage());
                }
            }

            System.out.println("Transaction failed: " + e.getMessage());

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
