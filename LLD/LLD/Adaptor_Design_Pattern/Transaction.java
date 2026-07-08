package Adaptor_Design_Pattern;

import java.time.LocalDateTime;

public class Transaction {

    private String transactionId;
    private String status;
    private LocalDateTime timestamp;

    public Transaction(
            String transactionId,
            String status) {

        this.transactionId = transactionId;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return "\nTransaction ID : " + transactionId +
               "\nStatus         : " + status +
               "\nTime           : " + timestamp;
    }
}