package Adaptor_Design_Pattern;

public class PaymentValidator {

    public static void validate(
            PaymentRequest request) {

        if(request.getAmount() <= 0)
            throw new IllegalArgumentException(
                    "Invalid Amount");

        if(request.getCardNumber().length() != 16)
            throw new IllegalArgumentException(
                    "Invalid Card Number");
    }
}