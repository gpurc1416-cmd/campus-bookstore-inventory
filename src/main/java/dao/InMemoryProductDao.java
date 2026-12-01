package dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import model.Product;
import java.util.ArrayList;

/**
 * In-memory implementation of ProductDao.
 *
 * Storage choice (the spec asks for an explanation):
 * a HashMap keyed by SKU. SKUs are unique, so they make natural keys, and
 * looking up, inserting, and deleting by SKU are all fast (average O(1)).
 * save() replacing an existing SKU is exactly how Map.put() already behaves.
 *
 * The map is private: only this class touches it. The service and controller never see it.
 * Every method stores or returns COPIES of products, so outside code can't change
 * the stored data without going through save().
 *
 * This class has no business rules. It only stores, finds, lists, and deletes.
 */
public class InMemoryProductDao implements ProductDao {
	
	// The "shelf": SKU -> Product. Lives only while the program runs.
    private final Map<String, Product> products = new HashMap<>();
    
    /** Inserts a new product, or replaces the one with the same SKU. */
    @Override
    public Product save(Product product) {
    	Product copy = new Product (product);    // store our own copy, so the caller can't change 
    	products.put (copy.getSku(), copy);      // put() inserts, or replaces if this SKU already
    	return new Product(copy);                // hand back a copy, never the stored object 
    }
    
    /** Returns the product in an Optional, or Optional.empty() if the SKU isn't stored. */
    @Override
    public Optional<Product> findBySku(String sku) {
    	Product found = products.get(sku);      // get() returns null if the SKU isn't in the 
    	if (found == null){
    		return Optional.empty();            // not found: empty box instead of null
    	}
    	return Optional.of(new Product(found)); // found: box holding a copy
    }
    
    /** Returns a NEW list of copies, so the map itself is never exposed. */
    @Override
    public List<Product> findAll() {
        List<Product> result = new ArrayList<>();
        for (Product p : products.values()) {
        	result.add(new Product(p));         // copy each product into the new list
        }
        return result;                          // empty list if there are no products
    }
    
    /** Removes the product. Returns true if something was removed, 
     * false if the SKU wasn't there. */
    @Override
    public boolean deleteBySku(String sku) {
    	Product removed = products.remove(sku); // remove() returns the removed product, or null
    	return removed != null;

    }
}
