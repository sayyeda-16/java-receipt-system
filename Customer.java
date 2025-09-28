// Import List interface
import java.util.ArrayList;
import java.util.List;

// Define Customer class
public class Customer {
    // Declare suggested attributes. All instance variables use the private modifier to promote encapsulation.
    private String customerName;
    private List<Receipt> receipts; // list of Receipt objects

    // Constructor, Getters, and Setters
    public Customer(String customerName) {
        this.customerName = customerName;
        this.receipts = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<Receipt> getReceipt() {
        return receipts;
    }

    public void setReceipt(List<Receipt> receipt) {
        this.receipts = receipt;
    }

    // viewReceipts method if user chooses to view receipts by customer
    public void viewReceipts() {
        if (receipts.isEmpty()) {
            System.out.println("No receipts found for this customer.");
            return;
        }
        System.out.println("Customer Receipts:");
        for (Receipt receipt : receipts) {
            double paymentAmount = receipt.getPaymentMethod().getPaymentAmount();
            System.out.println(receipt.toString(paymentAmount));
        }
    }

    // addReceipt method
    public void addReceipt(Receipt receipt) {
        receipts.add(receipt);
    }
}
