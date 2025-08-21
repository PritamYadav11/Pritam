public class Book {
    String title;
    String author;
    double price;
    Book(String title,String author,double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
        Book(String title,String author){
            this.title =title;
            this.author =author;
            this.price =100;
        }
        
    public static void main(String[] args){
        Book b1 = new Book("c++","rahul",500.0);
        System.out.println(b1.author);


    }
}
