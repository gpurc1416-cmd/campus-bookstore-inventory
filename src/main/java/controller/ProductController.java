package controller;

import request.CreateProductRequest;
import request.ProductMapper;
import service.ProductService;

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
        // TODO: validate request -> mapper.toProduct(request) -> productService.create(...)
        // TODO: return the created product, or a readable error message if rejected.
        return "TODO: handleCreate";
    }

    public String handleGet(String sku) {
        // TODO: productService.getRequired(sku); return details incl. current quantity.
        return "TODO: handleGet";
    }

    public String handleList() {
        // TODO: productService.list(); return details, or a message if the list is empty.
        return "TODO: handleList";
    }

    public String handleRestock(String sku, int quantityToAdd) {
        // TODO: productService.restock(...); return the updated inventory quantity.
        return "TODO: handleRestock";
    }

    public String handlePurchase(String sku, int quantityToBuy) {
        // TODO: productService.purchase(...); return purchased quantity and remaining inventory.
        return "TODO: handlePurchase";
    }

    public String handleDelete(String sku) {
        // TODO: productService.delete(sku); say whether it was removed or not found.
        return "TODO: handleDelete";
    }
}
