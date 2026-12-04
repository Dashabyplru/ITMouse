public class Test {
    public static void main(String[] args){
        Reader reader = new Reader();
        reader.setFullName("Петрова В.В.");
        reader.takeBook(1);
        reader.takeBook(new String[]{"Энциклопедия","!!!"});
        reader.returnBook(1);
        reader.returnBook(new String[]{"Энциклопедия","!!!"});
    }
}
