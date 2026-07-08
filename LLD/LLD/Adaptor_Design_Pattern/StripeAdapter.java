package Adaptor_Design_Pattern;

import java.util.UUID;

public class StripeAdapter
        implements PaymentProcessor {

    private StripeAPI stripe;

    public StripeAdapter(
            StripeAPI stripe) {

        this.stripe = stripe;
    }

    @Override
    public Transaction processPayment(
            PaymentRequest request) {

        PaymentValidator.validate(request);

        stripe.chargeCustomer(
                request.getAmount());

        String txId =
                "STP-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0,8);

        return new Transaction(
                txId,
                "SUCCESS");
    }
}
