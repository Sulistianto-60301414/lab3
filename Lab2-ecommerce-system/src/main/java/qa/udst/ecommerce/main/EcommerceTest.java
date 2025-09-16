package qa.udst.ecommerce.main;

import qa.udst.ecommerce.model.*;

public class EcommerceTest {
    public static void main(String[] args) {
        ProductInventory inventory = new ProductInventory();

        BaseProduct laptop = new PhysicalProduct(1, "Laptop", 1200.0, 2.5);
        BaseProduct ebook = new DigitalProduct(2, "E-Book", 15.99, "http://ebook.com");

        inventory.addProduct("P1", laptop);
        inventory.addProduct("D1", ebook, ProductCategory.DIGITAL);

        inventory.displayAllProducts();

        System.out.println("\n--- Testing ProductNotFoundException ---");
        try {
            BaseProduct product = inventory.getProduct("X1");
            product.displayDetails();
        } catch (ProductNotFoundException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}
