// ====================================================
// Main Class: Entry point of the program
// ====================================================
import java.io.*;
import java.util.*;

public class SupermarketManagementSystem {
    private static Inventory inventory = new Inventory();
    private static ArrayList<Sale> salesHistory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("SUPERMARKET MANAGEMENT SYSTEM");
        System.out.println("==================================");

        // Load existing data from files
        loadData();

        boolean running = true;

        while (running) {
            displayMainMenu();
            System.out.print("\nEnter your choice (1-8): ");
            int choice = getValidIntegerInput();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProductStock();
                    break;
                case 3:
                    removeProduct();
                    break;
                case 4:
                    searchProduct();
                    break;
                case 5:
                    displayAllProducts();
                    break;
                case 6:
                    makeSale();
                    break;
                case 7:
                    viewSalesReport();
                    break;
                case 8:
                    saveData();
                    System.out.println("\nThank you for using the system!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1-8.");
            }
        }
        scanner.close();
    }

    // ====================================================
    // Module 1: Display Main Menu
    // ====================================================
    private static void displayMainMenu() {
        System.out.println("\n========= MAIN MENU =========");
        System.out.println("1. Add Product");
        System.out.println("2. Update Product Stock");
        System.out.println("3. Remove Product");
        System.out.println("4. Search Product");
        System.out.println("5. Display All Products");
        System.out.println("6. Make a Sale");
        System.out.println("7. View Sales Report");
        System.out.println("8. Exit Program");
    }

    // ====================================================
    // Module 2: Add Product Feature
    // ====================================================
    private static void addProduct() {
        System.out.println("\n--- ADD NEW PRODUCT ---");
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Product Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter Product Price (FCFA): ");
        double price = getValidDoubleInput();

        System.out.print("Enter Initial Quantity: ");
        int quantity = getValidIntegerInput();

        // Generate unique ID
        String id = "P" + (inventory.getProductCount() + 1);

        Product newProduct = new Product(id, name, category, price, quantity);

        if (inventory.addProduct(newProduct)) {
            System.out.println("Product added successfully! ID: " + id);
        } else {
            System.out.println("Failed to add product!");
        }
    }

    // ====================================================
    // Module 3: Update Product Stock
    // ====================================================
    private static void updateProductStock() {
        System.out.println("\n--- UPDATE PRODUCT STOCK ---");
        System.out.println("1. Increase Stock");
        System.out.println("2. Decrease Stock");
        System.out.print("Enter choice (1-2): ");

        int choice = getValidIntegerInput();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();

        Product product = inventory.searchById(id);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = getValidIntegerInput();

        if (choice == 1) {
            inventory.increaseStock(id, quantity);
            System.out.println("Stock increased successfully!");
        } else if (choice == 2) {
            if (inventory.decreaseStock(id, quantity)) {
                System.out.println("Stock decreased successfully!");
            } else {
                System.out.println("Insufficient stock!");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // ====================================================
    // Module 4: Remove Product
    // ====================================================
    private static void removeProduct() {
        System.out.println("\n--- REMOVE PRODUCT ---");
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Product ID to remove: ");
        String id = scanner.nextLine();

        if (inventory.removeProduct(id)) {
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    // ====================================================
    // Module 5: Search Product
    // ====================================================
    private static void searchProduct() {
        System.out.println("\n--- SEARCH PRODUCT ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter choice (1-2): ");

        int choice = getValidIntegerInput();
        scanner.nextLine(); // Clear buffer

        if (choice == 1) {
            System.out.print("Enter Product ID: ");
            String id = scanner.nextLine();
            Product product = inventory.searchById(id);
            displayProduct(product);
        } else if (choice == 2) {
            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();
            ArrayList<Product> results = inventory.searchByName(name);
            displayProductList(results);
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // ====================================================
    // Module 6: Display All Products
    // ====================================================
    private static void displayAllProducts() {
        System.out.println("\n--- ALL PRODUCTS IN INVENTORY ---");
        ArrayList<Product> allProducts = inventory.getAllProducts();
        displayProductList(allProducts);

        // Check for low stock items
        ArrayList<Product> lowStockItems = inventory.getLowStockItems(5);
        if (!lowStockItems.isEmpty()) {
            System.out.println("\n⚠️ LOW STOCK WARNING!");
            System.out.println("The following items have low stock:");
            displayProductList(lowStockItems);
        }
    }

    // ====================================================
    // Module 7: Make a Sale (Core Business Logic)
    // ====================================================
    private static void makeSale() {
        System.out.println("\n--- PROCESS SALE ---");
        Sale sale = new Sale();
        boolean addingItems = true;

        while (addingItems) {
            displayAllProducts();
            System.out.print("\nEnter Product ID to add to sale (or 'done' to finish): ");
            String productId = scanner.nextLine();

            if (productId.equalsIgnoreCase("done")) {
                addingItems = false;
            } else {
                Product product = inventory.searchById(productId);
                if (product != null) {
                    System.out.print("Enter quantity: ");
                    int quantity = getValidIntegerInput();

                    if (product.getQuantity() >= quantity) {
                        sale.addItem(product, quantity);
                        inventory.decreaseStock(productId, quantity);
                        System.out.println("Item added to sale.");
                    } else {
                        System.out.println("Insufficient stock! Available: " + product.getQuantity());
                    }
                } else {
                    System.out.println("Product not found!");
                }
            }
        }

        if (sale.getItems().isEmpty()) {
            System.out.println("No items in sale. Cancelled.");
            return;
        }

        // Generate and display receipt
        System.out.println("\n" + sale.generateReceipt());

        // Record sale
        salesHistory.add(sale);
        System.out.println("\nSale completed successfully!");
    }

    // ====================================================
    // Module 8: View Sales Report
    // ====================================================
    private static void viewSalesReport() {
        System.out.println("\n--- SALES REPORT ---");

        if (salesHistory.isEmpty()) {
            System.out.println("No sales recorded yet.");
            return;
        }

        System.out.println("Total Sales: " + salesHistory.size());

        double totalRevenue = 0;
        System.out.println("\n=== SALES HISTORY ===");
        for (int i = 0; i < salesHistory.size(); i++) {
            Sale sale = salesHistory.get(i);
            System.out.println("\nSale #" + (i + 1));
            System.out.println("Time: " + sale.getSaleTime());
            System.out.println("Total: " + sale.getTotalAmount() + " FCFA");
            totalRevenue += sale.getTotalAmount();
        }

        System.out.println("\n=== SUMMARY ===");
        System.out.println("Total Revenue: " + totalRevenue + " FCFA");
        System.out.println("Average Sale: " + (totalRevenue / salesHistory.size()) + " FCFA");
    }

    // ====================================================
    // Module 9: File Handling - Load Data
    // ====================================================
    private static void loadData() {
        try {
            // Load products
            File productFile = new File("products.txt");
            if (productFile.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(productFile));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 5) {
                        Product product = new Product(
                                parts[0], parts[1], parts[2],
                                Double.parseDouble(parts[3]),
                                Integer.parseInt(parts[4])
                        );
                        inventory.addProduct(product);
                    }
                }
                reader.close();
                System.out.println("Products loaded from file.");
            }

            // Load sales (simplified version)
            File salesFile = new File("sales.txt");
            if (salesFile.exists()) {
                System.out.println("Sales history loaded from file.");
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // ====================================================
    // Module 10: File Handling - Save Data
    // ====================================================
    private static void saveData() {
        try {
            // Save products
            BufferedWriter writer = new BufferedWriter(new FileWriter("products.txt"));
            ArrayList<Product> products = inventory.getAllProducts();
            for (Product product : products) {
                writer.write(product.toFileString());
                writer.newLine();
            }
            writer.close();
            System.out.println("Products saved to file.");

            // Save sales (simplified version)
            writer = new BufferedWriter(new FileWriter("sales.txt"));
            writer.write("Sales count: " + salesHistory.size());
            writer.newLine();
            double total = 0;
            for (Sale sale : salesHistory) {
                total += sale.getTotalAmount();
            }
            writer.write("Total revenue: " + total + " FCFA");
            writer.close();
            System.out.println("Sales data saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // ====================================================
    // Utility Methods
    // ====================================================
    private static void displayProduct(Product product) {
        if (product != null) {
            System.out.println("\nProduct Details:");
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Price: " + product.getPrice() + " FCFA");
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("Status: " + (product.getQuantity() < 5 ? "LOW STOCK" : "In Stock"));
        } else {
            System.out.println("Product not found!");
        }
    }

    private static void displayProductList(ArrayList<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        System.out.println("\nID\tName\t\tCategory\tPrice\tQuantity");
        System.out.println("---------------------------------------------------");
        for (Product product : products) {
            System.out.printf("%-6s %-15s %-10s %-8.2f %-8d\n",
                    product.getId(),
                    product.getName(),
                    product.getCategory(),
                    product.getPrice(),
                    product.getQuantity());
        }
        System.out.println("Total: " + products.size() + " products");
    }

    private static int getValidIntegerInput() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.next(); // Clear invalid input
            }
        }
    }

    private static double getValidDoubleInput() {
        while (true) {
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter a valid price: ");
                scanner.next(); // Clear invalid input
            }
        }
    }
}

