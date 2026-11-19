package exception;

public class InsufficientStockException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public InsufficientStockException(String message) {
        super(message);
    }

}
