
import java.util.ArrayList;
import java.util.Iterator;

class ShoppingCart {

    static class Product {
        String name;
        double price;
        int quantity;

        Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double getAmount() {
            return price * quantity;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Amount: " + getAmount());
            System.out.println("--------------------");
        }
    }

    static ArrayList<Product> cart = new ArrayList<>();

    static void addProduct(String name, double price, int quantity) {
        cart.add(new Product(name, price, quantity));
        System.out.println(name + " added to cart");
    }

    static void removeProduct(String name) {
        Iterator<Product> it = cart.iterator();

        while (it.hasNext()) {
            Product p = it.next();

            if (p.name.equalsIgnoreCase(name)) {
                it.remove();
                System.out.println(name + " removed from cart");
                return;
            }
        }

        System.out.println("Product not found");
    }

    static void updateQuantity(String name, int quantity) {
        for (Product p : cart) {
            if (p.name.equalsIgnoreCase(name)) {
                p.quantity = quantity;
                System.out.println("Quantity updated");
                return;
            }
        }

        System.out.println("Product not found");
    }

    static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        System.out.println("\nShopping Cart");

        for (Product p : cart) {
            p.display();
        }
    }

    static void calculateTotal() {
        double total = 0;

        for (Product p : cart) {
            total += p.getAmount();
        }

        System.out.println("Total Cart Amount: " + total);
    }

    public static void main(String[] args) {

        addProduct("Laptop", 50000, 1);
        addProduct("Mouse", 500, 2);
        addProduct("Keyboard", 1000, 1);

        displayCart();

        updateQuantity("Mouse", 3);

        removeProduct("Keyboard");

        displayCart();

        calculateTotal();
    }
}
