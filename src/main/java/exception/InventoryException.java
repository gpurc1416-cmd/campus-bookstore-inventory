package exception;

/** Parent of all inventory errors, so the controller can catch them with one catch block. */
public class InventoryException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public InventoryException(String message) {
        super(message);
    }
}