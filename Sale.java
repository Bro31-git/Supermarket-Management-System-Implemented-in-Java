import java.util.*;
public class Sale {
    private ArrayList<String> items;
    private ArrayList<Integer> quantities;
    private ArrayList<Double> prices;
    private Date saleTime;

    public Sale() {
        items = new ArrayList<>();
        quantities = new ArrayList<>();
        prices = new ArrayList<>();
        saleTime = new Date();
    }

    // Add item to sale
    public void addItem(Product product, int quantity) {
        items.add(product.getName());
        quantities.add(quantity);
        prices.add(product.getPrice() * quantity);
    }

    // Calculate total amount
    public double getTotalAmount() {
        double total = 0;
        for (Double price : prices) {
            total += price;
        }
        return total;
    }

    // Generate receipt
    public String generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("==================================\n");
        receipt.append("        STORE RECEIPT\n");
        receipt.append("==================================\n");
        receipt.append("Item\t\tQty\tPrice\tTotal\n");
        receipt.append("----------------------------------\n");

        for (int i = 0; i < items.size(); i++) {
            receipt.append(String.format("%-15s %-5d %-6.2f %-6.2f\n",
                    items.get(i),
                    quantities.get(i),
                    prices.get(i)/quantities.get(i),
                    prices.get(i)));
        }

        receipt.append("==================================\n");
        receipt.append("Total Amount: " + getTotalAmount() + " FCFA\n");
        receipt.append("Sale Time: " + saleTime + "\n");
        receipt.append("Thank you for shopping with us!\n");
        receipt.append("==================================");

        return receipt.toString();
    }

    // Getter methods
    public ArrayList<String> getItems() { return items; }
    public Date getSaleTime() { return saleTime; }

}

