package qa.udst.ecommerce.model;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final List<BaseProduct> products = new ArrayList<>();

    public void addProduct(BaseProduct product) {
        if (product != null) {
            products.add(product);
        } else {
            throw new IllegalArgumentException("Cannot add null product to catalog.");
        }
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Catalog is empty.");
        } else {
            for (BaseProduct product : products) {
                product.displayDetails(); 
                System.out.println("-----------------------");
            }
        }
    }


    public List<BaseProduct> getProducts() {
        return new ArrayList<>(products);
    }
}
