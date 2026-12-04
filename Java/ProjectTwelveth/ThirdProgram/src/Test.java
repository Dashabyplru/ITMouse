public class Test {
    public static void main(String[] args) {
        Magazines qwerty = new Magazines("Cook");
        Book ajk = new Book("Abracadabra");
        Printable[] printable = new Printable[]{qwerty,ajk};
        Magazines.printMagazines(printable);
        Book.printBook(printable);
    }
}
