//scenario 3:
public class BookDemo {
    public static void main(){
        Book b1= new Book();
        Book b2= new Book();
        b2=b1;
        b2.addPages(20);
        b1.printBook();
        b2.printBook();
        // They both showed the updated number of pages because b1 and b2 are referring to the exact same object.
        //So there is only 1 object created in the memory
        Book b3= new Book();
        b3.setPages(0);
        b3.setTitle(null);
        System.out.println("The reference for b1 is: " + b1);
        System.out.println("The reference for b2 is: " + b2);
        System.out.println("The reference for b3 is: " + b3);

        //The reason for the references being different is:
        //We created a different object than b1 and b2 and we did not make it equal to them.
        //We just gave it the same initial values for it's variables.

    }
}
