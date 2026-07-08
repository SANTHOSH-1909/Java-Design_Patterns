package Adaptor_Design_Pattern;

public class PaymentService {

    private PaymentProcessor processor;

    public PaymentService(
            PaymentProcessor processor) {

        this.processor = processor;
    }

    public void makePayment(
            PaymentRequest request) {

        Transaction transaction =
                processor.processPayment(
                        request);

        System.out.println(
                "\nPAYMENT SUCCESS");

        System.out.println(
                transaction);
    }
}
