
import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;

public class Main12 {

    static Scanner sc = new Scanner(System.in);
    static String username = "root";
    static String password = "your_mysql_password";

    static Connection connect(String db) throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/" + db, username, password
        );
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== JDBC CRUD APPLICATIONS =====");
            System.out.println("1. Library Book Management");
            System.out.println("2. Hospital Patient Management");
            System.out.println("3. Banking Transaction Management");
            System.out.println("4. Online Course Enrollment");
            System.out.println("5. Vehicle Service Management");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: libraryMenu(); break;
                case 2: hospitalMenu(); break;
                case 3: bankMenu(); break;
                case 4: courseMenu(); break;
                case 5: vehicleMenu(); break;
                case 6:
                    System.out.println("Program ended!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static int menuChoice() {
        System.out.println("\n1. Insert");
        System.out.println("2. Display All");
        System.out.println("3. Search");
        System.out.println("4. Update");
        System.out.println("5. Delete");
        System.out.println("6. Special Display");
        System.out.println("7. Back to Main Menu");
        System.out.print("Enter choice: ");
        return sc.nextInt();
    }

    // TASK 6: LIBRARY BOOK MANAGEMENT

    static void libraryMenu() {
        while (true) {
            int ch = menuChoice();

            switch (ch) {
                case 1: insertBook(); break;
                case 2: displayBooks("SELECT * FROM books"); break;
                case 3: searchBook(); break;
                case 4: updateBook(); break;
                case 5: deleteRecord("library_db", "books", "book_id"); break;
                case 6:
                    displayBooks("SELECT * FROM books WHERE available_copies > 0");
                    break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void insertBook() {
        String sql = "INSERT INTO books (book_name, author, price, available_copies) VALUES (?, ?, ?, ?)";

        try (Connection con = connect("library_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Book name: ");
            String name = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Available copies: ");
            int copies = sc.nextInt();

            ps.setString(1, name);
            ps.setString(2, author);
            ps.setDouble(3, price);
            ps.setInt(4, copies);

            System.out.println(ps.executeUpdate() > 0 ?
                "Book inserted successfully!" : "Insertion failed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayBooks(String sql) {
        try (Connection con = connect("library_db");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("\nBook ID: " + rs.getInt("book_id"));
                System.out.println("Name: " + rs.getString("book_name"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Copies: " + rs.getInt("available_copies"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void searchBook() {
        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection con = connect("library_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter book ID: ");
            ps.setInt(1, sc.nextInt());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Book: " + rs.getString("book_name"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Copies: " + rs.getInt("available_copies"));
                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateBook() {
        String sql = "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?";

        try (Connection con = connect("library_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter new price: ");
            ps.setDouble(1, sc.nextDouble());

            System.out.print("Enter available copies: ");
            ps.setInt(2, sc.nextInt());

            System.out.print("Enter book ID: ");
            ps.setInt(3, sc.nextInt());

            System.out.println(ps.executeUpdate() > 0 ?
                "Book updated!" : "Book not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 7: HOSPITAL PATIENT MANAGEMENT

    static void hospitalMenu() {
        while (true) {
            int ch = menuChoice();

            switch (ch) {
                case 1: insertPatient(); break;
                case 2: displayPatients("SELECT * FROM patients"); break;
                case 3: searchPatient(); break;
                case 4: updatePatient(); break;
                case 5: deleteRecord("hospital_db", "patients", "patient_id"); break;
                case 6: displayDoctorPatients(); break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void insertPatient() {
        String sql = "INSERT INTO patients (patient_name, age, disease, doctor_name, consultation_fee) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = connect("hospital_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Patient name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Age: ");
            ps.setInt(2, sc.nextInt());
            sc.nextLine();

            System.out.print("Disease: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Doctor name: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Consultation fee: ");
            ps.setDouble(5, sc.nextDouble());

            System.out.println(ps.executeUpdate() > 0 ?
                "Patient registered!" : "Registration failed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayPatients(String sql) {
        try (Connection con = connect("hospital_db");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("patient_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor: " + rs.getString("doctor_name"));
                System.out.println("Fee: " + rs.getDouble("consultation_fee"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void searchPatient() {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (Connection con = connect("hospital_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter patient ID: ");
            ps.setInt(1, sc.nextInt());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Name: " + rs.getString("patient_name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));
                    System.out.println("Doctor: " + rs.getString("doctor_name"));
                    System.out.println("Fee: " + rs.getDouble("consultation_fee"));
                } else {
                    System.out.println("Patient not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updatePatient() {
        String sql = "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?";

        try (Connection con = connect("hospital_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("New doctor name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("New consultation fee: ");
            ps.setDouble(2, sc.nextDouble());

            System.out.print("Patient ID: ");
            ps.setInt(3, sc.nextInt());

            System.out.println(ps.executeUpdate() > 0 ?
                "Patient details updated!" : "Patient not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayDoctorPatients() {
        String sql = "SELECT * FROM patients WHERE doctor_name = ?";

        try (Connection con = connect("hospital_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter doctor name: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " - " +
                        rs.getString("patient_name") + " - " +
                        rs.getString("disease"));
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 8: BANKING TRANSACTION MANAGEMENT

    static void bankMenu() {
        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account Number");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: createAccount(); break;
                case 2: displayAccounts(); break;
                case 3: searchAccount(); break;
                case 4: bankTransaction(true); break;
                case 5: bankTransaction(false); break;
                case 6: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount() {
        String sql = "INSERT INTO accounts (account_holder, account_number, balance) VALUES (?, ?, ?)";

        try (Connection con = connect("bank_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Account holder: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Account number: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Opening balance: ");
            BigDecimal balance = sc.nextBigDecimal();

            if (balance.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("Balance cannot be negative!");
                return;
            }

            ps.setBigDecimal(3, balance);

            System.out.println(ps.executeUpdate() > 0 ?
                "Account created!" : "Account creation failed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayAccounts() {
        String sql = "SELECT * FROM accounts";

        try (Connection con = connect("bank_db");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("\nID: " + rs.getInt("account_id"));
                System.out.println("Holder: " + rs.getString("account_holder"));
                System.out.println("Account Number: " + rs.getString("account_number"));
                System.out.println("Balance: " + rs.getBigDecimal("balance"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void searchAccount() {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection con = connect("bank_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter account number: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Holder: " + rs.getString("account_holder"));
                    System.out.println("Account Number: " + rs.getString("account_number"));
                    System.out.println("Balance: " + rs.getBigDecimal("balance"));
                } else {
                    System.out.println("Account not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void bankTransaction(boolean deposit) {
        String sql;

        if (deposit) {
            sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        } else {
            sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";
        }

        try (Connection con = connect("bank_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter account number: ");
            String account = sc.nextLine();

            System.out.print("Enter amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Amount must be greater than zero!");
                return;
            }

            ps.setBigDecimal(1, amount);
            ps.setString(2, account);

            if (!deposit) {
                ps.setBigDecimal(3, amount);
            }

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(deposit ?
                    "Money deposited successfully!" :
                    "Money withdrawn successfully!");
            } else if (deposit) {
                System.out.println("Account not found!");
            } else {
                System.out.println("Account not found or insufficient balance!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 9: ONLINE COURSE ENROLLMENT

    static void courseMenu() {
        while (true) {
            int ch = menuChoice();

            switch (ch) {
                case 1: insertEnrollment(); break;
                case 2: displayEnrollments("SELECT * FROM enrollments"); break;
                case 3: searchEnrollment(); break;
                case 4: updateEnrollment(); break;
                case 5: deleteRecord("course_db", "enrollments", "enrollment_id"); break;
                case 6:
                    displayEnrollments("SELECT * FROM enrollments WHERE amount_paid < course_fee");
                    break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void insertEnrollment() {
        String sql = "INSERT INTO enrollments (student_name, email, course_name, course_fee, amount_paid, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = connect("course_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Student name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Email: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Course name: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Course fee: ");
            double fee = sc.nextDouble();

            System.out.print("Amount paid: ");
            double paid = sc.nextDouble();

            if (fee < 0 || paid < 0 || paid > fee) {
                System.out.println("Invalid fee or amount paid!");
                return;
            }

            String status = paid >= fee ? "Completed" : "Pending";

            ps.setDouble(4, fee);
            ps.setDouble(5, paid);
            ps.setString(6, status);

            System.out.println(ps.executeUpdate() > 0 ?
                "Enrollment inserted!" : "Insertion failed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayEnrollments(String sql) {
        try (Connection con = connect("course_db");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("\nEnrollment ID: " + rs.getInt("enrollment_id"));
                System.out.println("Student: " + rs.getString("student_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Course: " + rs.getString("course_name"));
                System.out.println("Course Fee: " + rs.getDouble("course_fee"));
                System.out.println("Paid: " + rs.getDouble("amount_paid"));
                System.out.println("Status: " + rs.getString("status"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void searchEnrollment() {
        String sql = "SELECT * FROM enrollments WHERE email = ?";

        try (Connection con = connect("course_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter student email: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Student: " + rs.getString("student_name"));
                    System.out.println("Course: " + rs.getString("course_name"));
                    System.out.println("Fee: " + rs.getDouble("course_fee"));
                    System.out.println("Paid: " + rs.getDouble("amount_paid"));
                    System.out.println("Status: " + rs.getString("status"));
                } else {
                    System.out.println("Enrollment not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateEnrollment() {
        String sql = "UPDATE enrollments SET amount_paid = ?, status = CASE WHEN ? >= course_fee THEN 'Completed' ELSE 'Pending' END WHERE enrollment_id = ? AND ? >= 0";

        try (Connection con = connect("course_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter new amount paid: ");
            double paid = sc.nextDouble();

            if (paid < 0) {
                System.out.println("Amount cannot be negative!");
                return;
            }

            System.out.print("Enter enrollment ID: ");
            int id = sc.nextInt();

            ps.setDouble(1, paid);
            ps.setDouble(2, paid);
            ps.setInt(3, id);
            ps.setDouble(4, paid);

            System.out.println(ps.executeUpdate() > 0 ?
                "Payment updated!" : "Enrollment not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // TASK 10: VEHICLE SERVICE MANAGEMENT

    static void vehicleMenu() {
        while (true) {
            System.out.println("\n===== VEHICLE SERVICE MENU =====");
            System.out.println("1. Register Service");
            System.out.println("2. Display All Services");
            System.out.println("3. Search by Vehicle Number");
            System.out.println("4. Update Service Status");
            System.out.println("5. Update Service Charge");
            System.out.println("6. Delete Completed Services");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: insertVehicleService(); break;
                case 2: displayVehicleServices(); break;
                case 3: searchVehicle(); break;
                case 4: updateVehicleStatus(); break;
                case 5: updateVehicleCharge(); break;
                case 6: deleteCompletedServices(); break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void insertVehicleService() {
        String sql = "INSERT INTO vehicle_services (customer_name, vehicle_number, vehicle_model, service_type, service_charge, service_status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = connect("vehicle_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Customer name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Vehicle number: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Vehicle model: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Service type: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Service charge: ");
            double charge = sc.nextDouble();

            if (charge < 0) {
                System.out.println("Charge cannot be negative!");
                return;
            }

            sc.nextLine();
            ps.setDouble(5, charge);
            ps.setString(6, "Pending");

            System.out.println(ps.executeUpdate() > 0 ?
                "Service registered!" : "Registration failed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayVehicleServices() {
        String sql = "SELECT * FROM vehicle_services";

        try (Connection con = connect("vehicle_db");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("\nService ID: " + rs.getInt("service_id"));
                System.out.println("Customer: " + rs.getString("customer_name"));
                System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
                System.out.println("Model: " + rs.getString("vehicle_model"));
                System.out.println("Service Type: " + rs.getString("service_type"));
                System.out.println("Charge: " + rs.getDouble("service_charge"));
                System.out.println("Status: " + rs.getString("service_status"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void searchVehicle() {
        String sql = "SELECT * FROM vehicle_services WHERE vehicle_number = ?";

        try (Connection con = connect("vehicle_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter vehicle number: ");
            ps.setString(1, sc.nextLine());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Customer: " + rs.getString("customer_name"));
                    System.out.println("Model: " + rs.getString("vehicle_model"));
                    System.out.println("Service: " + rs.getString("service_type"));
                    System.out.println("Charge: " + rs.getDouble("service_charge"));
                    System.out.println("Status: " + rs.getString("service_status"));
                } else {
                    System.out.println("Vehicle service record not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateVehicleStatus() {
        String sql = "UPDATE vehicle_services SET service_status = ? WHERE service_id = ?";

        try (Connection con = connect("vehicle_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            sc.nextLine();
            System.out.print("Enter new status: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter service ID: ");
            ps.setInt(2, sc.nextInt());

            System.out.println(ps.executeUpdate() > 0 ?
                "Service status updated!" : "Service record not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateVehicleCharge() {
        String sql = "UPDATE vehicle_services SET service_charge = ? WHERE service_id = ?";

        try (Connection con = connect("vehicle_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter new service charge: ");
            double charge = sc.nextDouble();

            if (charge < 0) {
                System.out.println("Charge cannot be negative!");
                return;
            }

            System.out.print("Enter service ID: ");
            ps.setDouble(1, charge);
            ps.setInt(2, sc.nextInt());

            System.out.println(ps.executeUpdate() > 0 ?
                "Service charge updated!" : "Service record not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void deleteCompletedServices() {
        String sql = "DELETE FROM vehicle_services WHERE service_status = 'Completed'";

        try (Connection con = connect("vehicle_db");
             PreparedStatement ps = con.prepareStatement(sql)) {

            int rows = ps.executeUpdate();
            System.out.println("Completed service records deleted: " + rows);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // COMMON DELETE METHOD

    static void deleteRecord(String db, String table, String column) {
        String sql = "DELETE FROM " + table + " WHERE " + column + " = ?";

        try (Connection con = connect(db);
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter ID to delete: ");
            ps.setInt(1, sc.nextInt());

            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ?
                "Record deleted successfully!" : "Record not found!");

            System.out.println("Affected rows: " + rows);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
