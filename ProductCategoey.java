
import java.util.TreeSet;

class Main {

    static TreeSet<String> categories = new TreeSet<>();

    static void addCategory(String name) {
        if (categories.add(name)) {
            System.out.println(name + " added successfully");
        } else {
            System.out.println(name + " already exists");
        }
    }

    static void searchCategory(String name) {
        if (categories.contains(name)) {
            System.out.println(name + " category found");
        } else {
            System.out.println(name + " category not found");
        }
    }

    static void removeCategory(String name) {
        if (categories.remove(name)) {
            System.out.println(name + " removed successfully");
        } else {
            System.out.println(name + " category not found");
        }
    }

    static void displayCategories() {
        System.out.println("\nProduct Categories:");

        if (categories.isEmpty()) {
            System.out.println("No categories available");
        } else {
            for (String category : categories) {
                System.out.println(category);
            }
        }
    }

    static void displayFirstAndLast() {
        if (categories.isEmpty()) {
            System.out.println("No categories available");
        } else {
            System.out.println("First Category: " + categories.first());
            System.out.println("Last Category: " + categories.last());
        }
    }

    public static void main(String[] args) {

        addCategory("Electronics");
        addCategory("Clothing");
        addCategory("Books");
        addCategory("Furniture");
        addCategory("Groceries");

        // Trying duplicate category
        addCategory("Books");

        // Display categories
        displayCategories();

        // Search category
        searchCategory("Electronics");
        searchCategory("Sports");

        // Remove category
        removeCategory("Furniture");

        // Display updated categories
        displayCategories();

        // First and last category
        displayFirstAndLast();
    }
}
