package qa.udst.ecommerce.main;

import qa.udst.ecommerce.model.*;
import java.util.*;

public class TestPolymorphism {
    public static void main(String[] args) {
        List<BaseProduct> products = new ArrayList<>();

        products.add(new PhysicalProduct(1, "Laptop", 1200.00, 2.5));
        products.add(new DigitalProduct(2, "E-Book", 15.99, "http://ebook.com"));
        products.add(new PhysicalProduct(3, "Phone", 800.00, 0.3));

        for (BaseProduct product : products) {
            product.displayDetails(); // 🔹 Polymorphism in action
        }
    }
}
