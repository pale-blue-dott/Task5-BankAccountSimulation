import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BankUtilities {
    private static List<Account> bankAccounts=new ArrayList<Account>();

    public static void defaultAccount(){
        List<Account> defAccounts = new ArrayList<>();

        bankAccounts.add(new Account("Ankit Kumar", 10000));
        bankAccounts.add( new Account("Chhotu", 500));
        bankAccounts.add(new Account("Abhishek", 1500));
        bankAccounts.add(new Account("Pankaj", 2700));
    }


    public static Account createAccount(Scanner scanner){
        System.out.print("Enter your bank account name: ");
        String name=scanner.nextLine();
        Account myAccount = new Account(name);
        System.out.println(myAccount);
        bankAccounts.add(myAccount);
        System.out.println("Your Account has been created.");
        return myAccount;
    }

    public static List<Transaction> myTransaction(Scanner scanner){
        int accountNo=scanner.nextInt();
        Account myAccount = null;
        for(Account account : bankAccounts){
            if(account.getAccountNumber()==accountNo){
                myAccount=account;
                break;
            }
        }
        return myAccount.getTransactions();
    }

    public static Transaction withdrawMoney(Scanner scanner){
        System.out.print("Enter amount to br withdrawn from the account: ");
        int amount=scanner.nextInt();
        Account account = BankApplication.getAccount();
        Transaction tx=account.withdraw(amount, account);
        return tx;
    }

    public static Transaction depositeMoney(Scanner scanner, Account sender){
        System.out.print("Enter amount to be deposited: ");
        int amount=scanner.nextInt();
        System.out.print("Enter account to deposite money to: ");
        int accountNo = scanner.nextInt();
        Account receipient = null;
        for(Account account : bankAccounts){
            if(account.getAccountNumber()==accountNo){
                receipient=account;
                break;
            }
        }
        if(receipient == null){
            System.out.println("Receipient account is invalid");
            return null;
        }
        Transaction tx=sender.deposite(amount,receipient);
        return tx;
    }


}
