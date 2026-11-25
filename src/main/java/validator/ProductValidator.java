package validator;

import exception.InvalidProductException;
import model.Product;

public class ProductValidator {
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
