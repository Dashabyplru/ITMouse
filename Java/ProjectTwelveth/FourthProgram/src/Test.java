public class Test {
    public static void main(String[] args){
        Year year = Year.Summer;
        switch(year){
            case Summer:
                System.out.println("Я люблю лето");
                year.getDescription();
                break;
            case Autumn:
                System.out.println("Я люблю осень");
                year.getDescription();
                break;
            case Winter:
                System.out.println("Я люблю зиму");
                year.getDescription();
                break;
            case Spring:
                System.out.println("Я люблю весну");
                year.getDescription();
                break;
        }
        for(Year a : Year.values()){
            System.out.println(a.getT());
        }
    }
}
