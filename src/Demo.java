//Scenario 2:
import java.util.Scanner;
public class Demo {
    public static void main() {

        Scanner sc1 = new Scanner(System.in);
        BankAccount a1 = new BankAccount();
        System.out.println("1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
        int y = sc1.nextInt();
        if (y == 1 || y == 2 || y == 3) {
            do {
                switch (y) {
                    case 1:
                        System.out.println("Enter the value you want to deposit");
                        int z = sc1.nextInt();
                        a1.deposit(z);
                        break;
                    case 2:
                        System.out.println("Enter the value you want to withdraw");
                        int k = sc1.nextInt();
                        a1.withdraw(k);
                        break;
                    case 3:
                        a1.accountDetails();
                        break;
                }
                System.out.println("\n1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
                y = sc1.nextInt();
            } while (y == 1 || y == 2 || y == 3);
        }
    }
}