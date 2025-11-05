package model;

import java.util.UUID;

public abstract class InventoryItem implements Item {
    protected UUID id;
    protected String name;
    protected double price;
    protected String description;

    public InventoryItem(String name, double price, String description) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
        this.description = description;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public String getName() { return name; }

    @Override
    public double getPrice() { return price; }

    @Override
    public String getDescription() { return description; }
}