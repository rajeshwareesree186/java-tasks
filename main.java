
import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("----------------");
    }
}

public class Main {
    public static void main(String[] args) {

        HashMap<Integer, Product> products = new HashMap<>();

        // Add products
        products.put(101, new Product(101, "Laptop", 50000, 5));
        products.put(102, new Product(102, "Mobile", 20000, 15));
        products.put(103, new Product(103, "Keyboard", 1000, 8));
        products.put(104, new Product(104, "Mouse", 500, 20));

        // Display all products
        System.out.println("All Products:");
        for (Product p : products.values()) {
            p.display();
        }

        // Update stock quantity
        int updateId = 101;

        if (products.containsKey(updateId)) {
            products.get(updateId).quantity += 10;
            System.out.println("Stock Updated Successfully");
        }

        // Search product by ID
        int searchId = 102;

        if (products.containsKey(searchId)) {
            System.out.println("\nProduct Found:");
            products.get(searchId).display();
        } else {
            System.out.println("Product Not Found");
        }

        // Products with stock below 10
        System.out.println("\nProducts with stock below 10:");

        for (Product p : products.values()) {
            if (p.quantity < 10) {
                p.display();
            }
        }

        // Calculate total inventory value
        double totalValue = 0;

        for (Product p : products.values()) {
            totalValue += p.price * p.quantity;
        }

        System.out.println("Total Inventory Value: " + totalValue);
    }
}
