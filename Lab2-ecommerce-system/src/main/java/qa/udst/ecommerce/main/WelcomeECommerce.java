package qa.udst.ecommerce.main;

import qa.udst.ecommerce.model.Order;
import qa.udst.ecommerce.model.PhysicalProduct;
import qa.udst.ecommerce.model.BaseProduct;
import qa.udst.ecommerce.model.DigitalProduct;

public class WelcomeECommerce {
    public static void main(String[] args) {
        Order order = new Order(1);

        
        order.addProduct(new PhysicalProduct(1, "Laptop", 1200.00, 23));
        order.addProduct(new DigitalProduct(2, "Talabat", 800.00, "http://example.qa"));
        order.calculateTotal();
        order.displayOrder();
    }
}
