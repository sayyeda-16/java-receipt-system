// Import List interface
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Define Receipt class
public class Receipt {
    // Declare suggested attributes. All instance variables use the private modifier to promote encapsulation.
    private Store store; // Store object
    private Customer customer; // Customer object
    private List<Item> items; // list of Item objects
    private double totalAmount; // Total amount of a specific receipt
    private Payment paymentMethod; // Payment object

    // Constructor, Getters, and Setters
    public Receipt(Store store, Customer customer) {
        this.store = store;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
        this.paymentMethod = null;
    }


    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Item> getItem() {
        return items;
    }

    public void setItem(List<Item> item) {
        this.items = item;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Payment getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(Payment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    private double paymentAmount;
    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    // addItem method
    public void addItem(Scanner scanner) {
        while (true) {
            System.out.println("Enter item name (or 'done' to finish): ");
            String itemName = scanner.next();
            if (itemName.equals("done")) {
                break;
            }
            System.out.println("Enter item price: ");
            double price = scanner.nextDouble();
            System.out.println("Enter item quantity: ");
            int quantity = scanner.nextInt();
            Item item = new Item(itemName, price, quantity);
            items.add(item); // Add item to the current receipt's items list
        }
    }

    // calculateTotal method
    public void calculateTotal() {
        double subtotal = 0;
        for (Item item : items) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        // Calculating Tax Rate (Assuming Ontario Only)
        double taxAmount = subtotal * 0.13;
        totalAmount = subtotal + taxAmount;
    }

    // toString method
        public String toString(double paymentAmount) {
            String receiptString = "-------------------------------------\n" +
                    "Store: " + store.getStoreName() + "\n" +
                    "Store Type: " + store.getStoreType() + "\n" +
                    "Customer: " + customer.getCustomerName() + "\n" +
                    "Payment Method: " + paymentMethod.getPaymentType() + "\n" +
                    "-------------------------------------\n" +
                    "Items:\n";

            for (Item item : items) {
                receiptString += String.format("\t%-20s x %-3d @ $%-8.2f\n", item.getItemName(), item.getQuantity(), item.getPrice());
            }

            receiptString += "-------------------------------------\n" +
                    "Total Amount with Tax: $%.2f\n" +
                    "Change: $%.2f\n" +
                    "-------------------------------------";

            return String.format(receiptString, totalAmount, paymentAmount - totalAmount);
        }
}
