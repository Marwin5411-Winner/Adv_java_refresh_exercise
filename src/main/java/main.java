import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import model.Product;
import service.InventoryManager;

public class main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        try {
            Product laptop = new Product("Laptop", 999.99, "Gaming laptop", 10, "Electronics");
            Product mouse = new Product("Mouse", 29.99, "Wireless mouse", 50, "Accessories");
            Product keyboard = new Product("Keyboard", 79.99, "Mechanical keyboard", 30, "Accessories");

            manager.addProduct(laptop);
            manager.addProduct(mouse);
            manager.addProduct(keyboard);

            // Transactions - In
            manager.stockIn(laptop.getId(), 5);
            manager.stockIn(mouse.getId(), 20);

            // Transactions - Out
            manager.stockOut(mouse.getId(), 10);
            manager.stockOut(keyboard.getId(), 5);

            // Display inventory
            manager.displayInventory();

            // Demonstrate exception handling - Insufficient stock
            System.out.println("\n=== Testing Exception handling ===");
            try {
                manager.stockOut(laptop.getId(), 100);
            } catch (InsufficientStockException e) {
                System.err.println("Error: " + e.getMessage());
            }

            try {
                manager.stockOut(java.util.UUID.randomUUID(), 5);
            } catch (ProductNotFoundException e) {
                System.err.println("Error: " + e.getMessage());
            }

        } catch (ProductNotFoundException | InsufficientStockException e) {
            System.err.println("Inventory Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}