
public class Magazines implements Printable {
    String name;
    public Magazines(String s) {
        this.name = s;
    }

    public void print() {
        System.out.println("Печатаем журналы");
    }
    public static void printMagazines(Printable[] printable){
        for(Printable a : printable){
            if(a instanceof Magazines){
                System.out.println(((Magazines)a).name);
            }
        }
    }
}
