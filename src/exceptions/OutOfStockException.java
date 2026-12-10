package exceptions;

public class OutOfStockException extends ShoppingException {

    public OutOfStockException(String message) {
        super(message);
    }
}
