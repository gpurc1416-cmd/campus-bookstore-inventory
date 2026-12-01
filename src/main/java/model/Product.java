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
    
    /** Empty constructor, so a product can built first and filled in with setter.*/

    public Product() {
    }
    
    /** Builds a product with all four fields at once used by ProductMapper.*/

    public Product(String sku, String name, Double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /** 
     * Copy constructor: makes a brand new product with the same values.
     * The DAO uses this to store and return copies, 
     * so the code outside can never change the store data by accident
      */
    public Product(Product other) {
        this(other.sku, other.name, other.price, other.quantity);
    }
    
    // ----- Getters and Setters -----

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
    
    /** Kept consistent with equals(): based on SKU only. */ 
    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }
    
    /** Readable text version, used whenever a Product is printed or joined to a String. */
    @Override
    public String toString() {
        return String.format("Product[sku= %s, name= %s, price= $%.2f, quantity= %d]",
                sku, name, price, quantity);
    }
}
