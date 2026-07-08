package Strategy_Design_Pattern;
public class GPayPayment
        implements PaymentStrategy {

    private String upiId;

    public GPayPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {

        System.out.println("\n========== GPAY ==========");
        System.out.println("UPI ID      : " + upiId);
        System.out.println("Amount Paid : ₹" + amount);
        System.out.println("Payment Successful");
    }
}