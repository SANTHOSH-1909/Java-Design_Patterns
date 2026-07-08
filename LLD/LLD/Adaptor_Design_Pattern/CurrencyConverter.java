package Adaptor_Design_Pattern;

public class CurrencyConverter {

    private static final double USD_TO_INR = 83.50;

    public static double convertToINR(
            double usdAmount) {

        return usdAmount * USD_TO_INR;
    }
}
