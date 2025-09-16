package qa.udst.ecommerce.model;

public class DigitalProduct extends BaseProduct {

    private String url;

    public DigitalProduct(int id, String name, double price, String url) {
        super(id, name, price);
        setUrl(url);
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be empty");
        }
        this.url = url;
    }

    @Override
    public void displayDetails() {
        System.out.println("Digital Product: " + getName() +
                           ", Price: $" + getPrice() +
                           ", URL: " + url);
    }
}
