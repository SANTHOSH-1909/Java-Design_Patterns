package Adaptor_Design_Pattern;

public class RazorpayAPI {

    public void createOrder(
            double amountINR) {

        System.out.println(
                "Razorpay Order Created");

        System.out.println(
                "Amount INR : ₹" + amountINR);
    }

    public void capturePayment() {

        System.out.println(
                "Razorpay Payment Captured");
    }
}
