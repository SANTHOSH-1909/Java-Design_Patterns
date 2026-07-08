package Adaptor_Design_Pattern;

import java.util.Scanner;

public class Main {

    public static void main(
            String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "1. Razorpay");

        System.out.println(
                "2. Stripe");

        System.out.print(
                "Choose Gateway : ");

        int choice =
                sc.nextInt();

        sc.nextLine();

        System.out.print(
                "Customer Name : ");

        String name =
                sc.nextLine();

        System.out.print(
                "Card Number : ");

        String card =
                sc.nextLine();

        System.out.print(
                "Amount (USD): ");

        double amount =
                sc.nextDouble();

        PaymentRequest request =
                new PaymentRequest(
                        name,
                        card,
                        "USD",
                        amount);

        PaymentProcessor processor;

        if(choice == 1) {

            processor =
                new RazorpayAdapter(
                    new RazorpayAPI());

        } else {

            processor =
                new StripeAdapter(
                    new StripeAPI());
        }

        PaymentService service =
                new PaymentService(
                        processor);

        service.makePayment(
                request);
    }
}
