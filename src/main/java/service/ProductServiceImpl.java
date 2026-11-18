package service;

import java.util.List;

import dao.ProductDao;
import model.Product;
import java.util.Optional;

/**
 * Business rules live here: duplicate-SKU checks, existence checks, and inventory math.
 * Talks to storage ONLY through the ProductDao interface (injected through the constructor).
 */
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public Product create(Product product) {
        // TODO: validate fields (sku/name not blank, price > 0, quantity >= 0).
        // TODO: reject if productDao.findBySku(sku) is present (duplicate SKU).
        // TODO: save through the DAO and return the result.
        if (product.getSku() == null || product.getSku().isBlank()) {
        	throw new IllegalArgumentException("SKU nis required");
        }
        if (product.getName() == null || product.getName().isBlank()) {
        	throw new IllegalArgumentException("Name is required");
        }
        if (product.getPrice() == null || product.getPrice() <= 0) {
        	throw new IllegalArgumentException("Price nmust be greater than 0");
        }
        if (product.getQuantity() < 0) {
        	throw new IllegalArgumentException("Quantity cannot be negative");    	
        }
        if (productDao.findBySku(product.getSku()).isPresent()) {
        	throw new IllegalArgumentException("A product with SKU" + product.getSku() + " already exists");	
        }
        
        return productDao.save(product);
        
    }

    @Override
    public Product getRequired(String sku) {
        // TODO: return the product, or throw if it doesn't exist. Must NOT change inventory.
    	Optional<Product> found = productDao.findBySku(sku);
    	if(found.isEmpty()) {
    		throw new IllegalArgumentException("Product not found: " + sku);
    	}
    	return found.get();
       
    }

    @Override
    public List<Product> list() {
        // TODO: return all products (empty list if none). Must NOT change inventory.
        return productDao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        // TODO: quantityToAdd must be > 0; SKU must exist.
        // TODO: add to quantity, save, return updated product.
        if(quantityToAdd <= 0) {
        	throw new IllegalArgumentException("Restock quatity must be greater than 0:  " + quantityToAdd);
        }
        Product product = getRequired(sku); // Must exist or this throws
        product.setQuantity(product.getQuantity() + quantityToAdd); // Update
        return productDao.save(product); // File it back on the shelf
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        // TODO: quantityToBuy must be > 0; SKU must exist.
        // TODO: reject if quantityToBuy > current quantity -- and do NOT call save() in that case.
        // TODO: subtract, save, return updated product.
        if (quantityToBuy <= 0) {
        	throw new IllegalArgumentException("Quantity to buy must be greater than 0: " + quantityToBuy);
        }
        Product product = getRequired(sku);
        if (quantityToBuy > product.getQuantity()) {
        	throw new IllegalArgumentException("Not enough stock for " + sku
        	        + ": requested " + quantityToBuy + ", available " + product.getQuantity());
        }
        product.setQuantity(product.getQuantity() - quantityToBuy);
        return productDao.save(product);
        
    }

    @Override
    public boolean delete(String sku) {
        // TODO: return productDao.deleteBySku(sku).
        return productDao.deleteBySku(sku);
    }
}
