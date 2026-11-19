package exception;

public class DuplicateSkuException extends InventoryException{
	private static final long serialVersionUID = 1L;
	public DuplicateSkuException(String message) {
        super(message);
    }

}
