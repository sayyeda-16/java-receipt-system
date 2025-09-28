
public class CreditCardPayment extends Payment {
    private String cardNumber;
    private String expirationDate;
    private String cvv;

    // Constructor
    public CreditCardPayment(String paymentType, double paymentAmount, String cardNumber, String expirationDate, String cvv) {
        super(paymentType, paymentAmount);
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
    }

}