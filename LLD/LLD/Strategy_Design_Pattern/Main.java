package Strategy_Design_Pattern;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PaymentContext context =
                new PaymentContext();

        System.out.println("===== PAYMENT GATEWAY =====");

        System.out.println("1. Credit Card");
        System.out.println("2. GPay");
        System.out.println("3. Bank Transfer");

        System.out.print("\nChoose Payment Method : ");
        int choice = sc.nextInt();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        PaymentStrategy strategy = null;

        switch (choice) {

            case 1:

                sc.nextLine();

                System.out.print(
                        "Enter Card Number : ");
                String cardNo =
                        sc.nextLine();

                System.out.print(
                        "Enter CVV : ");
                String cvv =
                        sc.nextLine();

                System.out.print(
                        "Enter Expiry Date (MM/YY) : ");
                String expiry =
                        sc.nextLine();

                strategy =
                        new CreditCardPayment(
                                cardNo,
                                cvv,
                                expiry);

                break;

            case 2:

                sc.nextLine();

                System.out.print(
                        "Enter UPI ID : ");

                String upiId =
                        sc.nextLine();

                strategy =
                        new GPayPayment(
                                upiId);

                break;

            case 3:

                sc.nextLine();

                System.out.print(
                        "Enter Account Number : ");

                String accountNo =
                        sc.nextLine();

                System.out.print(
                        "Enter IFSC Code : ");

                String ifsc =
                        sc.nextLine();

                strategy =
                        new BankTransferPayment(
                                accountNo,
                                ifsc);

                break;

            default:

                System.out.println(
                        "Invalid Choice");

                System.exit(0);
        }

        context.setStrategy(strategy);

        context.processPayment(amount);

        sc.close();
    }
}