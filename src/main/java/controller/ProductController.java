package controller;

import request.CreateProductRequest;
import request.ProductMapper;
import service.ProductService;
import model.Product;
import java.util.List;

import exception.InventoryException;

/**
 * Plain Java controller: the "front desk" of the app.
 *
 * Receives a ProductService through its constructor. Each method takes a request,
 * calls the service, and returns a readable String. There is no inventory math and
 * no datastore access here.
 *
 * Errors from the service are caught here and turned into "Error: ..." messages,
 * so a rejected request never crashes the program.
 */
public class ProductController {

    private final ProductService productService;
    private final ProductMapper mapper = new ProductMapper();

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    /** Converts the request into a Product (mapper), then asks the service to create it. */
    public String handleCreate(CreateProductRequest request) {
        if (request == null) {
        	return "Error: Request is required";
        }
    	try {
        	Product product = mapper.toProduct(request);      // request -> Product happens here, at the controller level
        	Product created = productService.create(product);
        	return "Created: " + created;
        } catch(InventoryException e){                       // one catch handles every custom exception.
        	return "Error: " + e.getMessage();
        }
    }
    
    /** Shows one product's details, including its current quantity. */
    public String handleGet(String sku) {
        try {
        	Product product = productService.getRequired(sku);
        	return "Found: " + product;
        } catch(InventoryException e) {
        	return "Error: " + e.getMessage();
        }
    }
    
    /** Shows every product, one per line, or a message if there are none. */
    public String handleList() {
        List<Product> products = productService.list();
        if (products.isEmpty()) {
        	return "No products in inventory.";
        } else {
        	String result = "Products: \n";
        	for (Product p: products) {
        		result += p+ "\n";
        	}
        	return result.trim();   // trim() removes the extra line break at the end
        }
    }
    
    /** Restocks a product and shows the new quantity. */
    public String handleRestock(String sku, int quantityToAdd) {
    	try {
    		Product product = productService.restock(sku, quantityToAdd);
    		return "Restocked " + quantityToAdd  +  " of " + sku +". New quantity: " + product.getQuantity();
    	} catch (InventoryException e) {
    		return "Error: " + e.getMessage();
    	}
    }
    
    /** Purchases a product and shows how many were bought and how many remain. */
    public String handlePurchase(String sku, int quantityToBuy) {
        try {
        	Product product = productService.purchase(sku, quantityToBuy);
        	return "Purchased " + quantityToBuy + " of "  + sku + ". Remaining: " + product.getQuantity();
        } catch (InventoryException e) {
    		return "Error: " + e.getMessage();
    	}
    }
    
    /** Deletes a product or tells the user is the product was not found. */
    public String handleDelete(String sku) {
        boolean removed = productService.delete(sku);
        if (removed) {
        	return "Deleted " + sku;
        } else {
        	return "Not found " + sku;
        }
    }
}
