//Scenario 2:
import java.util.Scanner;
public class BankAccount {
    private int accountID;
    private int balance;
    Scanner sc = new Scanner(System.in);
    public BankAccount(){
        accountID=1000;
        balance=1000;
    }
    public BankAccount(int a, int b){
        accountID=a;
        balance=b;
    }
    public int getAccountID(){
        return accountID;
    }
    public int getBalance(){
        return balance;
    }
    public void setAccountID(int a){
        accountID=a;
    }
    public void setBalance(int a){
        balance=a;
    }
    public void deposit(int a){
        if(a>0){
            balance += a;
        }
    }
    public void withdraw(int a){
        if(balance>=a){
            balance -= a;
        }
        else {
            System.out.println("Do you want to go into borrowing? (if yes press 0 if no press 1)");
            int x = sc.nextInt();
            if (x == 1) {
                System.out.println("Insufficient balance!");
            } else if (x == 0) {
                balance -= a;
            }
        }
    }
    public void accountDetails(){
        System.out.println("Your account balance is: " + balance);
        System.out.println("Your account ID is: " + accountID);
    }

}
