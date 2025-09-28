// Sayyeda Faruqui
// Student #: 100912573
// SOFE 2710U: Object-Oriented Programming and Design: Individual Programming Assignment
// November 20, 2024


// Import the ArrayList and Scanner classes
import java.util.ArrayList;
import java.util.Scanner;

// Define ReceiptSystem class and the main method
public class ReceiptSystem {
    public static void main(String[] args) {
        // Declare a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Create a list to store receipts
        ArrayList<Receipt> receipts = new ArrayList<>();

        // Create a list to store customers
        ArrayList<Customer> customers = new ArrayList<>();

        // Create a list to store stores
        ArrayList<Store> stores = new ArrayList<>();

        // Main loop to interact with the user
        while (true) {
            System.out.println("1. Add Receipt");
            System.out.println("2. View Receipts");
            System.out.println("3. Generate Reports");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // Add a receipt object
                    System.out.println("Enter store name: ");
                    String storeName = scanner.next();

                    // Check if the store exists before adding it
                    Store store = findStoreByName(stores, storeName, scanner);
                    if (store == null) {
                        store = new Store(storeName);
                        stores.add(store);
                    }

                    System.out.println("Enter store type (Retail, Online, Cosmetics, Clothing, Electronics, Grocery): ");
                    String storeType = scanner.next();
                    store.setStoreType(storeType);


                    System.out.println("Enter customer name: ");
                    String customerName = scanner.next();

                    // Check if the customer exists before adding it
                    Customer customer = findCustomerByName(customers, customerName, scanner);
                    if (customer == null) {
                        customer = new Customer(customerName);
                        customers.add(customer);
                    }

                    // Create a Receipt object
                    Receipt receipt = new Receipt(store, customer);

                    // Add items to the receipt
                    receipt.addItem(scanner);

                    // Calculate the total amount
                    receipt.calculateTotal();

                    // Print total and implement payment method selection
                    System.out.printf("Your total amount with tax is: $%.2f%n", receipt.getTotalAmount());
                    System.out.println("Select payment method (1: Credit Card, 2: Cash): ");
                    int paymentChoice = scanner.nextInt();
                    Payment paymentMethod = null;
                    double paymentAmount = 0;
                    if (paymentChoice == 1) {
                        // Create a CreditCardPayment object
                        System.out.println("Enter card number (15 or 16 digits WITHOUT SPACES): ");
                        String cardNumber = scanner.next();
                        System.out.println("Enter expiration date (MM/YY): ");
                        String expirationDate = scanner.next();
                        System.out.println("Enter CVV (3 digits): ");
                        String cvv = scanner.next();
                        System.out.println("Processing your payment! ");
                        paymentAmount = receipt.getTotalAmount(); // Use calculated total, assuming user pays exact amount with credit card
                        paymentMethod = new CreditCardPayment("Credit Card", paymentAmount, cardNumber, expirationDate, cvv);
                    } else if (paymentChoice == 2) {
                        System.out.println("Enter cash payment amount: ");
                        paymentAmount = scanner.nextDouble();

                        // Ensure sufficient payment
                        if (paymentAmount < receipt.getTotalAmount()) {
                            System.out.printf("Insufficient payment. Minimum payment required: $%.2f\n", receipt.getTotalAmount());
                            continue;
                        }
                        paymentMethod = new CashPayment("Cash", paymentAmount);
                    } else {
                        System.out.println("Invalid Payment Choice.");
                    }

                    // Set payment method on receipt
                    receipt.setPaymentMethod(paymentMethod);

                    // Add receipt to lists
                    receipts.add(receipt);
                    store.addReceipt(receipt);
                    customer.addReceipt(receipt);

                    break;
                case 2:
                    // View receipts
                    System.out.println("View receipts by:");
                    System.out.println("1. Customer");
                    System.out.println("2. Store");
                    System.out.print("Enter your choice: ");
                    int viewChoice = scanner.nextInt();

                    if (viewChoice == 1) {
                        System.out.print("Enter customer name: ");
                        String customerNameToView = scanner.next();
                        Customer customerToView = findCustomerByName(customers, customerNameToView, scanner);
                        if (customerToView != null) {
                            customerToView.viewReceipts();
                        } else {
                            System.out.println("Customer not found.");
                        }
                    } else if (viewChoice == 2) {
                        System.out.print("Enter store name: ");
                        String storeNameToView = scanner.next();
                        Store storeToView = findStoreByName(stores, storeNameToView, scanner);
                        if (storeToView != null) {
                            storeToView.viewReceipts();
                        } else {
                            System.out.println("Store not found.");
                        }
                    }

                    break;

                case 3:
                    // Generate reports
                    // Implement report generation methods here
                    System.out.println("Generate Reports:");
                    System.out.println("1. Total Sales");
                    System.out.println("2. Sales by Store and Store Type");
                    System.out.println("3. Sales by Customer");
                    System.out.print("Enter your choice: ");
                    int reportChoice = scanner.nextInt();

                    switch (reportChoice) {
                        case 1:
                            double totalSales = 0;
                            for (Receipt saleReceipt : receipts) {
                                totalSales += saleReceipt.getTotalAmount();
                            }
                            System.out.printf("Total Sales: $%.2f\n", totalSales);
                            break;

                        case 2:
                            System.out.printf("%-20s %-20s %10s\n", "Store Name", "Store Type", "Total Sales");
                            for (Store saleStore : stores) {
                                double storeSales = 0;
                                for (Receipt saleReceipt : saleStore.getReceipt()) {
                                    storeSales += saleReceipt.getTotalAmount();
                                }
                                System.out.printf("%-20s %-20s $%10.2f\n", saleStore.getStoreName(), saleStore.getStoreType(), storeSales);
                            }
                            break;

                        case 3:
                            System.out.printf("%-20s %10s\n", "Customer", "Total Sales");
                            for (Customer saleCustomer : customers) {
                                double customerSales = 0;
                                for (Receipt saleReceipt : saleCustomer.getReceipt()) {
                                    customerSales += saleReceipt.getTotalAmount();
                                }
                                System.out.printf("%-20s $%10.2f\n", saleCustomer.getCustomerName(), customerSales);
                            }
                            break;
                    }
                    break;

                case 4:
                    // Exit
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }

    // Helper methods
    private static Customer findCustomerByName(ArrayList<Customer> customers, String name, Scanner scanner) {
        for (Customer customer : customers) {
            if (customer.getCustomerName().equalsIgnoreCase(name)) {
                return customer;
            }
        }


        System.out.println("Customer not found. Do you want to create a new customer? (yes/no)");
        String createCustomer = scanner.next();


        if (createCustomer.equalsIgnoreCase("yes")) {
            Customer newCustomer = new Customer(name);
            customers.add(newCustomer);
            return newCustomer;
        } else {
            return null;
        }
    }


    private static Store findStoreByName(ArrayList<Store> stores, String name, Scanner scanner) {
        for (Store store : stores) {
            if (store.getStoreName().equalsIgnoreCase(name)) {
                return store;
            }
        }


        System.out.println("Store not found. Do you want to create a new store? (yes/no)");
        String createStore = scanner.next();


        if (createStore.equalsIgnoreCase("yes")) {
            Store newStore = new Store(name);
            stores.add(newStore);
            return newStore;
        } else {
            return null;
        }
    }
}
