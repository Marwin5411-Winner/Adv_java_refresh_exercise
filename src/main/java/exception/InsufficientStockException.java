package exception;

public class InsufficientStockException extends Exception {
    private int requestedQuantity;
    private int availableQuantity;

    public InsufficientStockException(int requestedQuantity, int availableQuantity) {
        super(String.format("Insufficient stock: requested %d, available %d",
            requestedQuantity, availableQuantity));
        this.requestedQuantity = requestedQuantity;
        this.availableQuantity = availableQuantity;
    }

    public int getRequestedQuantity() { return requestedQuantity; }
    public int getAvailableQuantity() { return availableQuantity; }
}