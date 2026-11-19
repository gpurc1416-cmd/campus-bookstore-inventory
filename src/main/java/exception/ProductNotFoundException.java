package exception;

public class ProductNotFoundException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public ProductNotFoundException(String message) {
        super(message);
    }

}
