
import java.util.*;

public class Main4 {
    public static void main(String[] args) {

        // Create Queue
        Queue<String> customers = new LinkedList<>();

        // Add customer tokens
        customers.add("Token 101 - Rahul");
        customers.add("Token 102 - Priya");
        customers.add("Token 103 - Kiran");
        customers.add("Token 104 - Suresh");

        // Display all pending tokens
        System.out.println("Pending Customer Tokens:");

        for (String customer : customers) {
            System.out.println(customer);
        }

        // Display next customer
        System.out.println("\nNext Customer:");
        System.out.println(customers.peek());

        // Process customer
        System.out.println("\nProcessing Customer:");
        System.out.println(customers.poll());

        // Display next customer after processing
        System.out.println("\nNext Customer:");
        System.out.println(customers.peek());

        // Display remaining pending tokens
        System.out.println("\nRemaining Pending Tokens:");

        for (String customer : customers) {
            System.out.println(customer);
        }

        // Display total pending customers
        System.out.println("\nTotal Pending Customers: "
                + customers.size());
    }
}
