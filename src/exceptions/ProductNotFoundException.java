package exceptions;

public class ProductNotFoundException extends ShoppingException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}