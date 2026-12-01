package uk.ac.westminster.products_api.exception;

// Thrown by the service when a product id does not exist.
// Unchecked, so callers are not forced to catch it: GlobalExceptionHandler turns it into a 404.
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product with id " + id + " not found");
    }
}
