// Sayyeda Faruqui
// Student #: 100912573
// SOFE 2710U: Object-Oriented Programming and Design: Individual Programming Assignment
// November 20, 2024
Receipt System
This program allows users to manage a receipt system for various stores and customers. It provides functionalities for adding receipts, viewing receipts by customer or store, and generating reports on sales.
Features
* Add receipts with details like store information, customer name, purchased items, and payment method (cash or credit card).
* View receipts based on customer name or store name.
* Generate reports on total sales, sales by store and type, and sales by customer.
Core Classes:
* Receipt: Represents a single receipt, storing information about the store, customer, purchased items (using an Item class), total amount, and payment method (using inheritance with Payment class).
* Customer: Represents a customer, storing their name and associated receipts.
* Store: Represents a store, storing its name, type, and associated receipts.
* Item: Represents an individual item purchased, with properties like name, quantity, and price.
* Payment (Superclass): Super class representing a payment method.
   * CreditCardPayment (Subclass): Represents a credit card payment, storing card number, expiration date, and CVV.
   * CashPayment (Subclass): Represents a cash payment, storing the amount paid.
Dependencies
This program requires Java to run. You will need to have Java installed on your system.
Running the Program
1. Compile the program using a Java compiler (e.g., javac ReceiptSystem.java).
2. Run the program using the java command (e.g., java ReceiptSystem).
Usage
The program presents a menu-driven interface for user interaction. Select the desired option from the displayed menu and follow the prompts.
Menu Options:
* 1. Add Receipt: Add a new receipt with store details, customer information, and purchased items.
* 2. View Receipts: View receipts based on customer name or store name.
* 3. Generate Reports: Generate reports on total sales, sales by store type, and sales by customer.
* 4. Exit: Exit the program.
Additional Notes
* The program assumes users pay the exact amount for credit card payments.
* For cash payments, users can enter an amount greater than the total to receive change.