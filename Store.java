// Import ArrayList class and List interface
import java.util.ArrayList;
import java.util.List;

// Define Store class
public class Store {
    // Declare suggested attributes. All instance variables use the private modifier to promote encapsulation.
    private String storeName;
    private List<Receipt> receipts; // list of Receipt objects
    private String storeType;

    // Constructor, Getters, and Setters
    public Store(String storeName) {
        this.storeName = storeName;
        this.receipts = new ArrayList<>();
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public List<Receipt> getReceipt() {
        return receipts;
    }

    public void setReceipt(List<Receipt> receipt) {
        this.receipts = receipt;
    }

    public String getStoreType() {
        return storeType;
    }

    public void setStoreType(String storeType) {
        this.storeType = storeType;
    }

    // viewReceipts method if user chooses to view receipts by store
    public void viewReceipts() {
        if (receipts.isEmpty()) {
            System.out.println("No receipts found for this store.");
            return;
        }
        System.out.println("Store Receipts:");
        for (Receipt receipt : receipts) {
            double paymentAmount = receipt.getPaymentMethod().getPaymentAmount();
            System.out.println(receipt.toString(paymentAmount));
        }
    }

    public void addReceipt(Receipt receipt) {
        this.receipts.add(receipt);
    }
}
