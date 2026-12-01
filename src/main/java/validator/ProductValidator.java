package validator;

import exception.InvalidProductException;
import model.Product;

/**
 * Checks that a product's fields are well-formed (extra credit: validator).
 *
 * This class only looks at the product in front of it. Rules that need to look
 * at stored data, like duplicate SKUs, stay in ProductServiceImpl.
 */
public class ProductValidator {
	
    /**
     * Throws InvalidProductException if any field is invalid.
     * If it finishes without throwing, the product passed.
     *
     * Each check tests for null FIRST: || stops at the first true,
     * so isBlank() is never called on a null value.
     */
	public void validate(Product product) {
        if (product.getSku() == null || product.getSku().isBlank()) {
        	throw new InvalidProductException("SKU is required");
        }
        if (product.getName() == null || product.getName().isBlank()) {
        	throw new InvalidProductException("Name is required");
        }
        if (product.getPrice() == null || product.getPrice() <= 0) {
        	throw new InvalidProductException("Price nmust be greater than 0");
        }
        if (product.getQuantity() < 0) {
        	throw new InvalidProductException("Quantity cannot be negative");    	
        }

	}

}
