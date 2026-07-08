package Strategy_Design_Pattern;
public class CreditCardPayment
        implements PaymentStrategy {

    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public CreditCardPayment(
            String cardNumber,
            String cvv,
            String expiryDate) {

        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double amount) {

        System.out.println("\n========== CREDIT CARD ==========");
        System.out.println("Card Number : " + cardNumber);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Amount Paid : ₹" + amount);
        System.out.println("Payment Successful");
    }
}