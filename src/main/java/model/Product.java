package model;

public class Product extends InventoryItem {
    private int quantity;
    private String category;

    public Product(String name, double price, String description, int quantity, String category) {
        super(name, price, description);
        this.quantity = quantity;
        this.category = category;
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCategory() { return category; }
}