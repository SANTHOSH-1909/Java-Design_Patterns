package Adaptor_Design_Pattern;

public class FraudDetectionService {

    public static boolean isFraudulent(
            double amount) {

        return amount > 100000;
    }
}