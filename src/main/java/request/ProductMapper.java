package request;

import model.Product;

/**
 * Shows explicitly how incoming request data becomes a Product.
 * Called from the controller (the spec says conversion happens at the controller level).
 */
public class ProductMapper {

    public Product toProduct(CreateProductRequest request) {
        // TODO: build and return a new Product from the request's sku, name, price, quantity.
        throw new UnsupportedOperationException("TODO: ProductMapper.toProduct");
    }
}
