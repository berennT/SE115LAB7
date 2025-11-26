// Bonus scenario:
import java.util.Scanner;
public class ProductDemo {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("How many products does the store has?");
        int x= sc.nextInt();
        sc.nextLine();
        Product [] products= new Product[x];
        for (int i = 0; i < x; i++) {
            products[i] = new Product();
        }
        for(int i=0;i<x;i++){
            System.out.println("Enter a name for a product");
            String y = sc.nextLine();
            products[i].setName(y);
            System.out.println("Enter the stock for this product");
            int z = sc.nextInt();
            sc.nextLine();
            products[i].setStock(z);
        }
        System.out.println("Enter the name of the product you want to buy");
        System.out.println("Names of the products are:");
        for(int i=0;i<x;i++){
            System.out.println(products[i].getName());
        }
        System.out.println("If you want to quit press Q");
        String k=sc.nextLine();
        if(k.equals("Q")|| k.equals("q")){
            System.out.println("Name and stock of the products are: ");
            for(int i=0;i<x;i++){
                products[i].printInfo();
            }
            return;
        }
        int sayac= 0;
        for(int i=0;i<x;i++){
            if(k.equals(products[i].getName())){
                break;
            }
            else{
                sayac++;
            }
        }
        if(sayac==x){
            System.out.println("No such product");
        }
        sayac=0;
        do{
            for(int i=0;i<x;i++){
                if(k.equals(products[i].getName())){
                    products[i].buyOne();
                }
            }
            System.out.println("Enter the name of the product you want to buy");
            System.out.println("Names of the products are:");
            for(int i=0;i<x;i++){
                System.out.println(products[i].getName());
            }
            System.out.println("If you want to quiz press Q");
             k=sc.nextLine();
            if(k.equals("Q")|| k.equals("q")){
                break;
            }

            for(int i=0;i<x;i++){
                if(k.equals(products[i].getName())){
                    break;
                }
                else{
                    sayac++;
                }
            }
            if(sayac==x){
                System.out.println("No such product");
            }
            sayac=0;
        }while(true);
        System.out.println("Name and stock of the products are: ");
        for(int i=0;i<x;i++){
            products[i].printInfo();
        }

    }
}
