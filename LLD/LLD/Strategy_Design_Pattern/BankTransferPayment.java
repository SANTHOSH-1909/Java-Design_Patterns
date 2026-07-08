package Strategy_Design_Pattern;
public class BankTransferPayment
        implements PaymentStrategy {

    private String accountNumber;
    private String ifscCode;

    public BankTransferPayment(
            String accountNumber,
            String ifscCode) {

        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    @Override
    public void pay(double amount) {

        System.out.println("\n========== BANK TRANSFER ==========");
        System.out.println("Account No  : " + accountNumber);
        System.out.println("IFSC Code   : " + ifscCode);
        System.out.println("Amount Paid : ₹" + amount);
        System.out.println("Payment Successful");
    }
}