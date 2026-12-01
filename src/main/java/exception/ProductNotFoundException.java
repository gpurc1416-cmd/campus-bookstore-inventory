package exception;

/** Thrown when a SKU doesn't exist in the inventory. */
public class ProductNotFoundException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public ProductNotFoundException(String message) {
        super(message);
    }

}
