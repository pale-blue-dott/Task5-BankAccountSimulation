import java.util.UUID;

public class Transaction {
    private Account sender;
    private Account receipient;
    private float amount;
    private UUID transactionId;

    public Transaction(Account sender, Account receipient, float amount) {
        this.sender = sender;
        this.receipient = receipient;
        this.amount=amount;
        this.transactionId=UUID.randomUUID();
    }

    @Override
    public String toString() {
        return "amount=" + amount + "\n"+
                "sender=" + sender.getAccountName() + "\n" +
                ", receipient=" + receipient.getAccountName() + "\n" +
                ", transactionId=" + transactionId + "\n"+
                '}' + "\n";
    }
}
