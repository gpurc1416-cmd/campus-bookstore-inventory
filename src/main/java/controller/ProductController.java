package controller;

import request.CreateProductRequest;
import request.ProductMapper;
import service.ProductService;
import model.Product;
import java.util.List;

import exception.InventoryException;

/**
 * Plain Java controller. Receives a ProductService through its constructor.
 * Every method returns a readable String. No inventory math and no datastore access here.
 */
public class ProductController {

    private final ProductService productService;
    private final ProductMapper mapper = new ProductMapper();

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public String handleCreate(CreateProductRequest request) {
        if (request == null) {
        	return "Error: Request is required";
        }
    	try {
        	Product product = mapper.toProduct(request);
        	Product created = productService.create(product);
        	return "Created: " + created;
        } catch(InventoryException e){
        	return "Error: " + e.getMessage();
        }
    }

    public String handleGet(String sku) {
        try {
        	Product product = productService.getRequired(sku);
        	return "Found: " + product;
        } catch(InventoryException e) {
        	return "Error: " + e.getMessage();
        }
    }

    public String handleList() {
        List<Product> products = productService.list();
        if (products.isEmpty()) {
        	return "No products in inventory.";
        } else {
        	String result = "Products: \n";
        	for (Product p: products) {
        		result += p+ "\n";
        	}
        	return result.trim();
        }
    }

    public String handleRestock(String sku, int quantityToAdd) {
    	try {
    		Product product = productService.restock(sku, quantityToAdd);
    		return "Restocked " + quantityToAdd  +  " of " + sku +". New quantity: " + product.getQuantity();
    	} catch (InventoryException e) {
    		return "Error: " + e.getMessage();
    	}
    }

    public String handlePurchase(String sku, int quantityToBuy) {
        try {
        	Product product = productService.purchase(sku, quantityToBuy);
        	return "Purchased " + quantityToBuy + " of "  + sku + ". Remaining: " + product.getQuantity();
        } catch (InventoryException e) {
    		return "Error: " + e.getMessage();
    	}
    }

    public String handleDelete(String sku) {
        boolean removed = productService.delete(sku);
        if (removed) {
        	return "Deleted " + sku;
        } else {
        	return "Not found " + sku;
        }
    }
}
