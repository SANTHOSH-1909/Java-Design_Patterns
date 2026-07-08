package Adaptor_Design_Pattern;

import java.util.UUID;

public class RazorpayAdapter
        implements PaymentProcessor {

    private RazorpayAPI razorpay;

    public RazorpayAdapter(
            RazorpayAPI razorpay) {

        this.razorpay = razorpay;
    }

    @Override
    public Transaction processPayment(
            PaymentRequest request) {

        PaymentValidator.validate(request);

        if(FraudDetectionService
                .isFraudulent(
                        request.getAmount())) {

            throw new RuntimeException(
                    "Fraudulent Transaction");
        }

        double inrAmount =
                CurrencyConverter
                        .convertToINR(
                                request.getAmount());

        razorpay.createOrder(inrAmount);

        razorpay.capturePayment();

        String txId =
                "RZP-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0,8);

        return new Transaction(
                txId,
                "SUCCESS");
    }
}