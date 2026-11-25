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
 * Talks to storage ONLY through the ProductDao interface (injected through the constructor).
 */
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    private final ProductValidator validator = new ProductValidator();

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public Product create(Product product) {
        validator.validate(product);
        if (productDao.findBySku(product.getSku()).isPresent()) {
            throw new DuplicateSkuException("A product with SKU " + product.getSku() + " already exists");
        }
        return productDao.save(product);
        
    }

    @Override
    public Product getRequired(String sku) {
    	Optional<Product> found = productDao.findBySku(sku);
    	if(found.isEmpty()) {
    		throw new ProductNotFoundException("Product not found: " + sku);
    	}
    	return found.get();
       
    }

    @Override
    public List<Product> list() {
        return productDao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        if(quantityToAdd <= 0) {
        	throw new InvalidProductException("Restock quantity must be greater than 0:  " + quantityToAdd);
        }
        Product product = getRequired(sku); // Must exist or this throws
        product.setQuantity(product.getQuantity() + quantityToAdd); // Update
        return productDao.save(product); // File it back on the shelf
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

    @Override
    public boolean delete(String sku) {
        return productDao.deleteBySku(sku);
    }
}
