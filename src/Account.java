import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Account {
    private static int totalAccount=0;
    private int accountNumber;
    private String accountName;
    private float credits;
    private Stack<Transaction> transactions=new Stack<>();

    public Account(String name){
        Account.totalAccount=++Account.totalAccount;
        this.accountNumber=Account.totalAccount;
        this.credits=0.00f;
        this.accountName=name;
    }

    public Account(String name, int amount){
        Account.totalAccount=++Account.totalAccount;
        this.accountNumber=Account.totalAccount;
        this.credits=(float)amount;
        this.accountName=name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public float getCredits() {
        return credits;
    }

    public void setCredits(float credits) {
        this.credits = this.credits + credits;
    }

    public Stack<Transaction> getTransactions() {
        return transactions;
    }

    public Transaction withdraw(int amount, Account account){
        if(this.credits>amount){
            this.credits = this.credits - amount;
            account.setCredits(this.credits - amount);
            Transaction tx= new Transaction(this, account, amount);
            this.transactions.push(tx);
            return tx;
        }
        System.out.println("Insufficient Credits in your account.");
        return null;

    }

    public Transaction deposite(int amount, Account account){
        if(this.credits>amount){
            this.credits=this.credits-amount;
            account.setCredits(account.credits+amount);
            Transaction tx= new Transaction(this, account, amount);
            this.transactions.push(tx);
            account.getTransactions().push(tx);
            System.out.println("Your transaction for " +amount+ " was successful.");
            return tx;
        }
        System.out.println("Insufficient Credits in your account.");
        return null;

    }



    @Override
    public String toString() {
        return "accountNumber=" + accountNumber +
                ", accountName='" + accountName + '\'' +
                ", credits=" + Float.toString(credits) ;

    }
}
