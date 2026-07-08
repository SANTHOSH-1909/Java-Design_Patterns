package Adaptor_Design_Pattern;

public class PaymentRequest {

    private String customerName;
    private String cardNumber;
    private String currency;
    private double amount;

    public PaymentRequest(
            String customerName,
            String cardNumber,
            String currency,
            double amount) {

        this.customerName = customerName;
        this.cardNumber = cardNumber;
        this.currency = currency;
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }
}