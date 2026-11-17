import controller.ProductController;
import dao.InMemoryProductDao;
import dao.ProductDao;
import request.CreateProductRequest;
import service.ProductService;
import service.ProductServiceImpl;

/**
 * Simulates requests by calling controller methods (no web server needed).
 * Wiring goes bottom-up: DAO -> Service -> Controller, each injected through a constructor.
 */
public class Main {

    public static void main(String[] args) {
        ProductDao dao = new InMemoryProductDao();          // swap for a file-backed DAO later (extra credit)
        ProductService service = new ProductServiceImpl(dao);
        ProductController controller = new ProductController(service);

        System.out.println("=== 1. Successful product creation ===");
        System.out.println(controller.handleCreate(
                new CreateProductRequest("NB-001", "Spiral Notebook", 3.99, 10)));

        System.out.println("\n=== 2. Duplicate-SKU rejection ===");
        System.out.println(controller.handleCreate(
                new CreateProductRequest("NB-001", "Another Notebook", 4.50, 5)));

        System.out.println("\n=== 3. Product retrieval and listing ===");
        System.out.println(controller.handleGet("NB-001"));
        System.out.println(controller.handleList());

        System.out.println("\n=== 4. Successful restocking ===");
        System.out.println(controller.handleRestock("NB-001", 5));

        System.out.println("\n=== 5. Successful purchasing ===");
        System.out.println(controller.handlePurchase("NB-001", 3));

        System.out.println("\n=== 6. Insufficient-stock rejection (inventory unchanged) ===");
        System.out.println(controller.handlePurchase("NB-001", 100));
        System.out.println(controller.handleGet("NB-001"));

        System.out.println("\n=== 7. Deletion, then deleting a missing product ===");
        System.out.println(controller.handleDelete("NB-001"));
        System.out.println(controller.handleDelete("NB-001"));
    }
}
