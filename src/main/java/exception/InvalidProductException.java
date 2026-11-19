package exception;

public class InvalidProductException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public InvalidProductException(String message) {
        super(message);
    }

}
