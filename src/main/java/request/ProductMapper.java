package request;

import model.Product;

/**
 * Converts incoming request data (CreateProductRequest) into a Product.
 *
 * The spec says this conversion happens at the controller level, so the controller
 * calls this mapper before handing anything to the service. Keeping it in its own
 * class means the controller doesn't build Products by hand, and the service only
 * ever works with Product objects.
 */
public class ProductMapper {
	
    /**
     * Copies each field off the request and into a new Product.
     * The order matches the Product constructor: sku, name, price, quantity.
     */
    public Product toProduct(CreateProductRequest request) {
        return new Product(request.getSku(),request.getName(), request.getPrice(), request.getQuantity());
    }
}
