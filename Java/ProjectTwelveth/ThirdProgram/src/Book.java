
public class Book implements Printable {
    String name;
    public Book(String c) {
        this.name = c;
    }
    public void print() {
        System.out.println("Печатаем книги");
    }
    public static void printBook(Printable[] printable){
        for(Printable a : printable){
            if(a instanceof Book){
                System.out.println(((Book)a).name);
            }
        }
    }
}


