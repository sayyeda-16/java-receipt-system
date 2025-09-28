// Define Payment class
public class Payment {
    // Declare suggested attributes. All instance variables use the private modifier to promote encapsulation.
    private String paymentType;
    private double paymentAmount;

    // Constructor, Getters, and Setters
    public Payment(String paymentType, double paymentAmount) {
        this.paymentType = paymentType;
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
}