import java.util.List;
import java.util.Scanner;

public class BankApplication {
    private static Account account = new Account("Sahu", 2000);

    public static void main(String[] args){


        while(true){
            System.out.println("Welcome to the banking Application");
            System.out.println("Enter 1 to create your account: ");
            System.out.println("Enter 2 to check transactions: ");
            System.out.println("Enter 3 to deposite money(to someone): ");
            System.out.println("Enter 4 to withdraw money from account: ");
            System.out.println("Enter 5 to check account balance: ");
            System.out.print("Enter your choice: ");

            BankUtilities.defaultAccount();
            Scanner scanner = new Scanner(System.in);

            int userInput=scanner.nextInt();
            switch(userInput){
                case 1 : account=BankUtilities.createAccount(scanner);  break;
                case 2 : System.out.println(account.getTransactions()); break;
                case 3 : BankUtilities.depositeMoney(scanner, BankApplication.account); break;
                case 4 : BankUtilities.withdrawMoney(scanner); break;
                case 5 : System.out.println(getAccountBalance()); break;
                default : System.out.println("Invalid Input."); break;
            }
            //scanner.close();
            System.out.println("<----------------------------------------------------------->");
        }

    }

    public static float getAccountBalance(){
        return account.getCredits();
    }


    public static Account getAccount() {
        return account;
    }
}
