import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Point p = new Point();
        p.setX(12);
        p.setY(13);
        Circle c = new Circle();
        c.setCenter(p);
        c.setR(5);

        // -end of scenario 0-

        //first error I got is about the class being public
        //If we want to open a class in a method that is called a local class
        //A local class cannot be considered public or private
        //Also there can only be 1 public top-level class in a java file
        //The second error I got after deleting the word public:
        //The complier is giving errors to almost everything including functions and statements
        //(*)Statements like println should be in a method/constructor/initializer
        //We opened a new class which means we are no longer in the main method
        //So the * condition is not satisfied
        //I also saw 2 others errors while trying stuff about this situation:
        //"Illegal start of expression" is the first one:
        //This occurs when statements are written directly inside a class body instead of a method.
        //"Class, interface, or enum expected" is the second one:
        //This occurs when code appears outside the class structure or braces are misaligned.
        //I'm deleting this new class to continue my work now
        Student s1 = new Student();
        s1.printStudentInfo();
        //when I write these lines in the main method the assigned values are:
        //name=null age=0

        //-end of scenario 1.3-

        //When I use both kinds of constructors as asked:
        //It now writes the values I assigned with the default constructor.
        //The reason for that is, default constructor gives the variables default values and I did not change them.
        //But I did not get any errors because:
        //There is nothing wrong with giving initial values to variables before creating parameters.

        //-end of scenario 1-

        Scanner sc2 = new Scanner(System.in);
        BankAccount b1 = new BankAccount();
        b1.setAccountID(126);
        b1.setBalance(2000);
        System.out.println("Please choose the operation you want to do in your FIRST bank account");
        System.out.println("1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
        int y = sc2.nextInt();
        if (y == 1 || y == 2 || y == 3) {
            do {
                switch (y) {
                    case 1:
                        System.out.println("Enter the value you want to deposit");
                        int z = sc2.nextInt();
                        b1.deposit(z);
                        break;
                    case 2:
                        System.out.println("Enter the value you want to withdraw");
                        int k = sc2.nextInt();
                        b1.withdraw(k);
                        break;
                    case 3:
                        b1.accountDetails();
                        break;
                }
                System.out.println("\n1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
                y = sc2.nextInt();
            } while (y == 1 || y == 2 || y == 3);
        }




        BankAccount b2 = new BankAccount();
        b2.setAccountID(127);
        b2.setBalance(3000);
        System.out.println("Please choose the operation you want to do in your SECOND bank account");
        System.out.println("1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
        int l = sc2.nextInt();
        if (l == 1 || l == 2 || l == 3) {
            do {
                switch (l) {
                    case 1:
                        System.out.println("Enter the value you want to deposit");
                        int z = sc2.nextInt();
                        b2.deposit(z);
                        break;
                    case 2:
                        System.out.println("Enter the value you want to withdraw");
                        int k = sc2.nextInt();
                        b2.withdraw(k);
                        break;
                    case 3:
                        b2.accountDetails();
                        break;
                }
                System.out.println("\n1 → Deposit\n2 → Withdraw\n3 → Account Details \n4 → Exit");
                l = sc2.nextInt();
            } while (l == 1 || l == 2 || l == 3);
        }

        System.out.println("Your first account's account ID is: " + b1.getAccountID());
        System.out.println("Your first account's current balance is: " + b1.getBalance());
        System.out.println("Your second account's account ID is: " + b2.getAccountID());
        System.out.println("Your second account's current balance is: " + b2.getBalance());

        System.out.println("Do you want to change your account ID for your first account?");
        System.out.println("If yes press 0 if no press 1");
        int m = sc2.nextInt();
        if(m==0){
            System.out.println("Please write your new account ID");
            int n = sc2.nextInt();
            int nn= b1.getAccountID();
            b1.setAccountID(n);
            System.out.println("Your old ID for the first account was: " + nn);
            System.out.println("Your new ID for the first account is: " + b1.getAccountID());
        }

        System.out.println("Do you want to change your account ID for your second account?");
        System.out.println("If yes press 0 if no press 1");
        int h = sc2.nextInt();
        if(h==0){
            System.out.println("Please write your new account ID");
            int g = sc2.nextInt();
            int gg= b2.getAccountID();
            b2.setAccountID(g);
            System.out.println("Your old ID for the second account was: " + gg);
            System.out.println("Your new ID for the second account is: " + b2.getAccountID());
        }
        //-end of scenario2-
        //scenario 3 and bonus scenario are in other classes as asked
    }
}
