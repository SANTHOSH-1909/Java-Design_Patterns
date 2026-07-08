package Adaptor_Design_Pattern;

public interface PaymentProcessor {

    Transaction processPayment(
            PaymentRequest request);
}
