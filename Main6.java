
import java.util.*;

public class Main6 {
    public static void main(String[] args) {

        // Create Stack
        Stack<String> operations = new Stack<>();

        // Push operations
        operations.push("Type Hello");
        operations.push("Type World");
        operations.push("Delete Text");
        operations.push("Change Font");

        // Display operation history
        System.out.println("Operation History:");

        for (String operation : operations) {
            System.out.println(operation);
        }

        // Display last performed operation
        if (!operations.isEmpty()) {
            System.out.println("\nLast Performed Operation: "
                    + operations.peek());
        }

        // Undo most recent operation
        if (!operations.isEmpty()) {
            String undo = operations.pop();
            System.out.println("\nUndo Operation: " + undo);
        } else {
            System.out.println("\nNo Operations to Undo");
        }

        // Display history after undo
        System.out.println("\nUpdated Operation History:");

        for (String operation : operations) {
            System.out.println(operation);
        }

        // Display last operation after undo
        if (!operations.isEmpty()) {
            System.out.println("\nLast Performed Operation: "
                    + operations.peek());
        } else {
            System.out.println("\nNo Operations Available");
        }

        // Handle empty stack
        operations.clear();

        if (operations.isEmpty()) {
            System.out.println("\nNo Operations to Undo");
        }
    }
}
