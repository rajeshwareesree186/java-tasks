
import java.util.*;

public class Main7 {
    public static void main(String[] args) {

        // Create Stack
        Stack<String> history = new Stack<>();

        // Push visited URLs
        history.push("www.google.com");
        history.push("www.youtube.com");
        history.push("www.facebook.com");
        history.push("www.instagram.com");

        // Display navigation history
        System.out.println("Browser History:");

        for (String url : history) {
            System.out.println(url);
        }

        // Display current page
        if (!history.isEmpty()) {
            System.out.println("\nCurrent Page: " + history.peek());
        }

        // Back operation
        if (history.size() > 1) {
            history.pop();

            System.out.println("\nBack Operation Successful");
            System.out.println("Previous Page: " + history.peek());
        } else {
            System.out.println("\nNo Previous Page Available");
        }

        // Display updated navigation history
        System.out.println("\nUpdated Browser History:");

        for (String url : history) {
            System.out.println(url);
        }

        // Perform another back operation
        if (history.size() > 1) {
            history.pop();
            System.out.println("\nPrevious Page: " + history.peek());
        } else {
            System.out.println("\nNo Previous Page Available");
        }
    }
}
