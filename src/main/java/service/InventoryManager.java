package service;

import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import model.Product;
import model.Transaction;

import java.util.*;

public class InventoryManager {
    private Map<UUID, Product> inventory;
    private List<Transaction> transactions;

    public InventoryManager() {
        this.inventory = new HashMap<>();
        this.transactions = new ArrayList<>();
    }

    public void addProduct(Product product) throws IllegalArgumentException {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        inventory.put(product.getId(), product);
        System.out.println("Product added: " + product.getName());
    }

    public Product getProduct(UUID id) throws ProductNotFoundException {
        Product product = inventory.get(id);
        if (product == null) {
            throw new ProductNotFoundException("Product with ID " + id + " not found");
        }
        return product;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(inventory.values());
    }

    public void stockIn(UUID productId, int quantity) throws ProductNotFoundException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        Product product = getProduct(productId);
        product.setQuantity(product.getQuantity() + quantity);
        transactions.add(new Transaction(productId, "IN", quantity));
        System.out.println("Stock IN: " + quantity + " units of " + product.getName());
    }

    public void stockOut(UUID productId, int quantity)
            throws ProductNotFoundException, InsufficientStockException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        Product product = getProduct(productId);

        if (product.getQuantity() < quantity) {
            throw new InsufficientStockException(quantity, product.getQuantity());
        }

        product.setQuantity(product.getQuantity() - quantity);
        transactions.add(new Transaction(productId, "OUT", quantity));
        System.out.println("Stock OUT: " + quantity + " units of " + product.getName());
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactions);
    }

    public void displayInventory() {
        System.out.println("\n=== Current Inventory ===");
        for (Product p : inventory.values()) {
            System.out.printf("%s - Qty: %d - Price: $%.2f - Category: %s%n",
                p.getName(), p.getQuantity(), p.getPrice(), p.getCategory());
        }
    }
}