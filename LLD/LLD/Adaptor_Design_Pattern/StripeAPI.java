package Adaptor_Design_Pattern;

public class StripeAPI {

    public void chargeCustomer(
            double amountUSD) {

        System.out.println(
                "Stripe Charged $" +
                amountUSD);
    }
}
