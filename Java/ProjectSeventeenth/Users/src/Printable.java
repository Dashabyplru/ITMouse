public interface Printable {
    void print();
}
class Book {
    public static void main(String[] args) {
        Printable printable = new Printable() {
            @Override
            public void print() {
                System.out.println("Пришла новая книга!");
            }
        };
        printable.print();
    }
}