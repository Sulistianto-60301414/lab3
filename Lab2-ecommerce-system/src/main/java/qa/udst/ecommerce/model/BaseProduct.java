package qa.udst.ecommerce.model;

public abstract class BaseProduct {
    private int id;
    private String name;
    private double price;

    public BaseProduct(int id, String name, double price) {
        setId(id);
        setName(name);
        setPrice(price);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Product: " + name + ", Price: $" + price);
    }
}
