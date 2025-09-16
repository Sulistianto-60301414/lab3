package qa.udst.ecommerce.main;

import qa.udst.ecommerce.model.*;

public class TestInventory {
    public static void main(String[] args) {
        ProductInventory inventory = new ProductInventory();

        BaseProduct p1 = new PhysicalProduct(1, "Laptop", 1200.00, 2.5);
        BaseProduct p2 = new DigitalProduct(2, "E-Book", 15.99, "http://ebook.com");

        inventory.addProduct("P1", p1);
        inventory.addProduct("D1", p2, ProductCategory.DIGITAL);

        inventory.displayAllProducts();
    }
}
