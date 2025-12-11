
public class Product {
    // Private attributes for encapsulation
    private String id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    // Constructor to initialize product
    public Product(String id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter methods (Encapsulation)
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    // Setter methods for updating product details
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }

    // Stock management methods
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    public boolean decreaseQuantity(int amount) {
        if (amount <= this.quantity) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }

    // Method to format product data for file storage
    public String toFileString() {
        return id + "," + name + "," + category + "," + price + "," + quantity;
    }

}
