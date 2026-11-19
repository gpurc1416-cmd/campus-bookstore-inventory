package request;

import dao.ProductDao;
import model.Product;

/**
 * Shows explicitly how incoming request data becomes a Product.
 * Called from the controller (the spec says conversion happens at the controller level).
 */
public class ProductMapper {

    public Product toProduct(CreateProductRequest request) {
        return new Product(request.getSku(),request.getName(), request.getPrice(), request.getQuantity());
    }
}
