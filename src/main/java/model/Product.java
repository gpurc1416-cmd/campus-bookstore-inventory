package model;

import java.util.Objects;

/**
 * A product sold by the campus bookstore.
 * Fields match the project spec exactly: sku, name, price (Double), quantity (int).
 */
public class Product {

    private String sku;       // unique product identifier
    private String name;      // product's name
    private Double price;     // price of one unit
    private int quantity;     // units currently available

    public Product() {
    }

    public Product(String sku, String name, Double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /** Copy constructor, handy so the DAO can store/return copies instead of shared objects. */
    public Product(Product other) {
        this(other.sku, other.name, other.price, other.quantity);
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

    /** Two products are the same product if they have the same SKU. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return Objects.equals(sku, other.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return String.format("Product[sku= %s, name= %s, price= $%.2f, quantity= %d]",
                sku, name, price, quantity);
    }
}
