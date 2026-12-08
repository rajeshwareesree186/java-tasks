
import java.util.HashSet;

class Email{

    static HashSet<String> emails = new HashSet<>();

    static void addEmail(String email) {
        if (emails.add(email)) {
            System.out.println(email + " added successfully");
        } else {
            System.out.println(email + " already exists");
        }
    }

    static void searchEmail(String email) {
        if (emails.contains(email)) {
            System.out.println(email + " found");
        } else {
            System.out.println(email + " not found");
        }
    }

    static void removeEmail(String email) {
        if (emails.remove(email)) {
            System.out.println(email + " removed successfully");
        } else {
            System.out.println(email + " not found");
        }
    }

    static void displayEmails() {
        System.out.println("\nUnique Email Addresses:");

        if (emails.isEmpty()) {
            System.out.println("No email addresses available");
        } else {
            for (String email : emails) {
                System.out.println(email);
            }
        }
    }

    public static void main(String[] args) {

        addEmail("john@gmail.com");
        addEmail("alice@gmail.com");
        addEmail("bob@gmail.com");

        // Trying to add duplicate email
        addEmail("john@gmail.com");

        // Search email
        searchEmail("alice@gmail.com");
        searchEmail("xyz@gmail.com");

        // Remove email
        removeEmail("bob@gmail.com");

        // Display all emails
        displayEmails();
    }
}
