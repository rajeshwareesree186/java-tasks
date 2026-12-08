
import java.util.LinkedHashSet;

class Main9 {

    static LinkedHashSet<String> contacts = new LinkedHashSet<>();

    static void addContact(String name) {
        if (contacts.add(name)) {
            System.out.println(name + " added successfully");
        } else {
            System.out.println(name + " already exists");
        }
    }

    static void removeContact(String name) {
        if (contacts.remove(name)) {
            System.out.println(name + " removed successfully");
        } else {
            System.out.println(name + " not found");
        }
    }

    static void searchContact(String name) {
        if (contacts.contains(name)) {
            System.out.println(name + " found in contacts");
        } else {
            System.out.println(name + " not found");
        }
    }

    static void displayContacts() {
        System.out.println("\nContact List:");

        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
        } else {
            for (String name : contacts) {
                System.out.println(name);
            }
        }
    }

    public static void main(String[] args) {

        addContact("Rahul");
        addContact("Priya");
        addContact("Arjun");
        addContact("Sneha");

        // Trying duplicate contact
        addContact("Rahul");

        // Search contacts
        searchContact("Priya");
        searchContact("Kiran");

        // Remove contact
        removeContact("Arjun");

        // Display contacts
        displayContacts();
    }
}
