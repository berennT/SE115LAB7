// Bonus scenario:
public class Product {

    private int stock;
    private String name;

    public int getStock() {
        return stock;
    }

    public String getName() {
        return name;
    }

    public void setName(String a) {
        name = a;
    }

    public void setStock(int a) {
        stock = a;
    }
    public Product(){
        name = "null";
        stock=0;
    }
    public void buyOne(){
        if(stock>=1){
            stock-=1;
        }
        else{
            System.out.println("Out of stock");
        }
    }
    public void printInfo(){
        System.out.println("Product name is: " + name);
        System.out.println("Product stock is: " + stock);
    }
}
