package qa.udst.ecommerce.model;

import java.util.*;

public class ProductInventory {
    private Map<String, BaseProduct> products = new HashMap<>();

    
    public void addProduct(String id, BaseProduct product) {
        if (id == null || product == null) {
            throw new IllegalArgumentException("ID or product cannot be null");
        }
        products.put(id, product);
    }

    public void addProduct(String id, BaseProduct product, ProductCategory category) {
        if (id == null || product == null || category == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        products.put(id, product);
        System.out.println("Product added with category: " + category);
    }

   
    public BaseProduct getProduct(String id) {
        BaseProduct product = products.get(id);
        if (product == null) {
            throw new ProductNotFoundException("Product with ID '" + id + "' not found.");
        }
        return product;
    }

    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
        } else {
            for (Map.Entry<String, BaseProduct> entry : products.entrySet()) {
                System.out.print("Key: " + entry.getKey() + " → ");
                entry.getValue().displayDetails();
            }
        }
    }
}
