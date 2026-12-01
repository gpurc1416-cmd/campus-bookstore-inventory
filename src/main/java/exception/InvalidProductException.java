package exception;

/** Thrown when product data or a quantity is invalid (blank SKU/name, price <= 0, 
 * negative or zero amounts). */
public class InvalidProductException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public InvalidProductException(String message) {
        super(message);
    }

}
