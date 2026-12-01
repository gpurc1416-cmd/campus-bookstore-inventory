package exception;


/** Thrown when creating a product whose SKU is already in the inventory. */
public class DuplicateSkuException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public DuplicateSkuException(String message) {
        super(message);
    }

}
