//scenario 3:
public class Book {
    private String title;
    private int pages;
    public void setTitle(String a){
        title=a;
    }
    public void setPages(int a){
        pages=a;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }
    public Book(){
        title = null;
        pages=0;
    }
    public Book(String a, int b){
        title=a;
        pages=b;
    }
    public void addPages(int a){
        pages+=a;
    }
    public void printBook(){
        System.out.println("The title of the book is: " + title);
        System.out.println("Number of pages of the book is: " + pages);
    }
}
