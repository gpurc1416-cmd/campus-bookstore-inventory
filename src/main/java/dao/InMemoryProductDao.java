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
 * Storage choice (spec asks you to explain this):
 * a HashMap keyed by SKU. SKUs are unique, so they make natural keys, and
 * lookup / insert / delete by SKU are all fast (average O(1)).
 * save() replacing an existing SKU is exactly how Map.put() behaves.
 *
 * The map is private: only this class touches it. The service and controller never see it.
 */
public class InMemoryProductDao implements ProductDao {

    private final Map<String, Product> products = new HashMap<>();

    @Override
    public Product save(Product product) {
        // TODO: insert or replace by SKU, then return the saved product.
        // Tip: store a copy (new Product(product)) so outside code can't change stored data by accident.
    	Product copy = new Product (product);
    	products.put (copy.getSku(), copy);
    	return new Product(copy);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        // TODO: return Optional.empty() when the SKU isn't in the map.
    	Product found = products.get(sku); // look up the SKU (null if isn't there)
    	if (found == null){
    		return Optional.empty();  // not on the shelf - empty box
    	}
    	return Optional.of(new Product(found)); // on the shelf: box with a copy inside
    }

    @Override
    public List<Product> findAll() {
        // TODO: return a NEW list (not the map's values() view) so the backing collection isn't exposed.
        List<Product> result = new ArrayList<>();
        for (Product p : products.values()) {
        	result.add(new Product(p));
        }
        return result;
    }

    @Override
    public boolean deleteBySku(String sku) {
        // TODO: return true if something was removed, false otherwise.
    	Product removed = products.remove(sku);
    	return removed != null;

    }
}
