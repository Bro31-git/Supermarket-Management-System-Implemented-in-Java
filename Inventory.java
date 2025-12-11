//import java.util.ArrayList;
//This was a very crazy project
import java.util.*;
public class Inventory {

        private ArrayList<Product> products;

        public Inventory() {
            products = new ArrayList<>();
        }

        // Add a new product to inventory
        public boolean addProduct(Product product) {
            // Check if product ID already exists
            for (Product p : products) {
                if (p.getId().equals(product.getId())) {
                    return false;
                }
            }
            products.add(product);
            return true;
        }

        // Remove product by ID
        public boolean removeProduct(String id) {
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getId().equals(id)) {
                    products.remove(i);
                    return true;
                }
            }
            return false;
        }

        // Search product by ID
        public Product searchById(String id) {
            for (Product product : products) {
                if (product.getId().equalsIgnoreCase(id)) {
                    return product;
                }
            }
            return null;
        }

        // Search products by name (can return multiple)
        public ArrayList<Product> searchByName(String name) {
            ArrayList<Product> results = new ArrayList<>();
            for (Product product : products) {
                if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                    results.add(product);
                }
            }
            return results;
        }

        // Get all products
        public ArrayList<Product> getAllProducts() {
            return new ArrayList<>(products);
        }

        // Get low stock items
        public ArrayList<Product> getLowStockItems(int threshold) {
            ArrayList<Product> lowStock = new ArrayList<>();
            for (Product product : products) {
                if (product.getQuantity() < threshold) {
                    lowStock.add(product);
                }
            }
            return lowStock;
        }

        // Stock management methods
        public boolean increaseStock(String id, int amount) {
            Product product = searchById(id);
            if (product != null) {
                product.increaseQuantity(amount);
                return true;
            }
            return false;
        }

        public boolean decreaseStock(String id, int amount) {
            Product product = searchById(id);
            if (product != null) {
                return product.decreaseQuantity(amount);
            }
            return false;
        }

        // Get total number of products
        public int getProductCount() {
            return products.size();
        }



}
