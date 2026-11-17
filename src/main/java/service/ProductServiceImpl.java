package service;

import java.util.List;

import dao.ProductDao;
import model.Product;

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
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.create");
    }

    @Override
    public Product getRequired(String sku) {
        // TODO: return the product, or throw if it doesn't exist. Must NOT change inventory.
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.getRequired");
    }

    @Override
    public List<Product> list() {
        // TODO: return all products (empty list if none). Must NOT change inventory.
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.list");
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        // TODO: quantityToAdd must be > 0; SKU must exist.
        // TODO: add to quantity, save, return updated product.
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.restock");
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        // TODO: quantityToBuy must be > 0; SKU must exist.
        // TODO: reject if quantityToBuy > current quantity -- and do NOT call save() in that case.
        // TODO: subtract, save, return updated product.
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.purchase");
    }

    @Override
    public boolean delete(String sku) {
        // TODO: return productDao.deleteBySku(sku).
        throw new UnsupportedOperationException("TODO: ProductServiceImpl.delete");
    }
}
