package hotel;

public class Payment {
    private double amount;
    private PaymentMethod method;

    public Payment(double amount, PaymentMethod method) {
        this.amount = amount;
        this.method = method;
    }

    public void processPayment() {
        System.out.println("Processing " + method + " payment for $" + amount);
    }
}
