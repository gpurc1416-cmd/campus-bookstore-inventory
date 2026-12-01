package service;

import java.util.List;
import java.util.Optional;

import dao.ProductDao;
import exception.DuplicateSkuException;
import exception.InsufficientStockException;
import exception.InvalidProductException;
import exception.ProductNotFoundException;
import model.Product;
import validator.ProductValidator;

/**
 * Business rules live here: duplicate-SKU checks, existence checks, and inventory math.
 *
 * Talks to storage ONLY through the ProductDao interface, which is passed in through
 * the constructor. That means the service doesn't know or care how products are stored.
 *
 * Every rule is checked BEFORE anything is saved. If a check fails, the method throws
 * right away and save() is never reached, so a rejected request never changes inventory.
 */
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;                                // storage, injected
    private final ProductValidator validator = new ProductValidator();  // field-level checks (extra credit)

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }
    
    /**
     * Creates a new product.
     * Rejects bad fields (via the validator) and duplicate SKUs before saving.
     */
    @Override
    public Product create(Product product) {
        validator.validate(product);  // throws InvalidProductException if any field is bad
        
        // The duplicate check needs the DAO, so it stays here in the service, not in the validator.
        if (productDao.findBySku(product.getSku()).isPresent()) {
            throw new DuplicateSkuException("A product with SKU " + product.getSku() + " already exists");
        }
        return productDao.save(product);
        
    }
    
    /**
     * Returns the product, or throws if it doesn't exist.
     * Only reads, so inventory never changes.
     */
    @Override
    public Product getRequired(String sku) {
    	Optional<Product> found = productDao.findBySku(sku);
    	if(found.isEmpty()) {
    		throw new ProductNotFoundException("Product not found: " + sku);
    	}
    	return found.get();   // take the product out of the Optional
       
    }
    
    /** Returns all products (an empty list if there are none). Only reads. */
    @Override
    public List<Product> list() {
        return productDao.findAll();
    }
    
    /**
     * Adds stock to an existing product.
     * The amount must be greater than 0, and the SKU must exist.
     */
    @Override
    public Product restock(String sku, int quantityToAdd) {
        if(quantityToAdd <= 0) {
        	throw new InvalidProductException("Restock quantity must be greater than 0:  " + quantityToAdd);
        }
        Product product = getRequired(sku);                         // Must exist or this throws
        product.setQuantity(product.getQuantity() + quantityToAdd); // Update
        return productDao.save(product);                            // File it back on the shelf
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        if (quantityToBuy <= 0) {
        	throw new InvalidProductException("Quantity to buy must be greater than 0: " + quantityToBuy);
        }
        Product product = getRequired(sku);
        if (quantityToBuy > product.getQuantity()) {
        	throw new InsufficientStockException("Not enough stock for " + sku
        	        + ": requested " + quantityToBuy + ", available " + product.getQuantity());
        }
        product.setQuantity(product.getQuantity() - quantityToBuy);
        return productDao.save(product);
        
    }
    
    /**
     * Removes stock when a product is bought.
     */
    @Override
    public boolean delete(String sku) {
        return productDao.deleteBySku(sku);
    }
}
