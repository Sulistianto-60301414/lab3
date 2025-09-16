package qa.udst.ecommerce.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<BaseProduct> products = new ArrayList<>();
    private double totalPrice;
    public List<BaseProduct> getProducts() {
        return new ArrayList<>(products); 
    }
    

    public Order(int orderId) {
        this.orderId = orderId;
    }

    public void addProduct(BaseProduct product) {
        if (product != null) {
            products.add(product);
        } else {
            throw new IllegalArgumentException("Cannot add null product to order.");
        }
    }

    public void calculateTotal() {
        totalPrice = 0;
        for (BaseProduct product : products) {
            totalPrice += product.getPrice();
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        if (products.isEmpty()) {
            System.out.println("No products in this order.");
        } else {
            for (BaseProduct product : products) {
                product.displayDetails(); // ✅ Polymorphism: calls the correct override
                System.out.println("--------------------");
            }
        }
        System.out.println("Total Price: $" + totalPrice);
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
