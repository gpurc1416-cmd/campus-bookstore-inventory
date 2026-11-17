package request;

/**
 * Incoming data for creating a product, before it is validated and turned into a Product.
 * Think of it like a filled-out form: it holds what the user typed, nothing more.
 */
public class CreateProductRequest {

    private String sku;
    private String name;
    private Double price;
    private int quantity;

    public CreateProductRequest() {
    }

    public CreateProductRequest(String sku, String name, Double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "CreateProductRequest[sku=" + sku + ", name=" + name
                + ", price=" + price + ", quantity=" + quantity + "]";
    }
}
