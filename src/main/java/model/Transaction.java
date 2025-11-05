package model;

import java.util.Date;
import java.util.UUID;

public class Transaction {
    private UUID transactionId;
    private UUID productId;
    private String type;
    private int quantity;
    private Date timestamp;

    public Transaction(UUID productId, String type, int quantity) {
        this.transactionId = UUID.randomUUID();
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.timestamp = new Date();
    }

    public UUID getTransactionId() { return transactionId; }
    public UUID getProductId() { return productId; }
    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public Date getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("Transaction[%s] %s %d units at %s",
            transactionId, type, quantity, timestamp);
    }
}