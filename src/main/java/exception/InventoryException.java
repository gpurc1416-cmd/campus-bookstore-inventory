package exception;

/**
 * Parent of all inventory errors (extra credit: custom exceptions).
 *
 * Every custom exception extends this class, so the controller can catch all of them
 * with a single catch (InventoryException e).
 *
 * It extends RuntimeException (an "unchecked" exception) on purpose: checked exceptions
 * would force "throws ..." to be added to the method signatures, and the professor's
 * interfaces must not be changed.
 */
public class InventoryException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public InventoryException(String message) {
        super(message);   // pass the message up so e.getMessage() returns it.
    }
}