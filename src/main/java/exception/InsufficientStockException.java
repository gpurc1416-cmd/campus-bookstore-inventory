package exception;

/** Thrown when a purchase asks for more units than are in stock. */
public class InsufficientStockException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public InsufficientStockException(String message) {
        super(message);
    }

}
