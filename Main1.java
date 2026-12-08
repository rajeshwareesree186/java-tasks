
import java.util.*;

public class Main1 {
    public static void main(String[] args) {

        // Create HashMap
        HashMap<String, String> contacts = new HashMap<>();

        // Add contacts
        contacts.put("Rahul", "9876543210");
        contacts.put("Priya", "9876543211");
        contacts.put("Kiran", "9876543212");

        // Display all contacts
        System.out.println("All Contacts:");

        for (String name : contacts.keySet()) {
            System.out.println(name + " : " + contacts.get(name));
        }

        // Search mobile number using name
        String searchName = "Priya";

        if (contacts.containsKey(searchName)) {
            System.out.println("\nMobile Number: " + contacts.get(searchName));
        } else {
            System.out.println("\nContact Not Found");
        }

        // Update mobile number
        String updateName = "Rahul";

        if (contacts.containsKey(updateName)) {
            contacts.put(updateName, "9123456780");
            System.out.println("\nContact Updated Successfully");
        } else {
            System.out.println("\nContact Not Found");
        }

        // Check whether contact already exists
        String checkName = "Kiran";

        if (contacts.containsKey(checkName)) {
            System.out.println("\nContact Already Exists");
        } else {
            System.out.println("\nContact Does Not Exist");
        }

        // Delete contact
        String deleteName = "Priya";

        if (contacts.containsKey(deleteName)) {
            contacts.remove(deleteName);
            System.out.println("\nContact Deleted Successfully");
        } else {
            System.out.println("\nContact Not Found");
        }

        // Display updated contacts
        System.out.println("\nFinal Contact Directory:");

        for (String name : contacts.keySet()) {
            System.out.println(name + " : " + contacts.get(name));
        }
    }
}
