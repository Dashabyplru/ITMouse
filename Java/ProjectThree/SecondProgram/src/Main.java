import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Введите 6 значное число");
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        int six = count % 10;
        count /= 10;
        int five = count % 10;
        count /= 10;
        int four = count % 10;
        count /= 10;
        int three = count % 10;
        count /= 10;
        int two = count % 10;
        count /= 10;
        int one = count % 10;
        if(one + two + three > four + five + six){
            System.out.println(one + "+" + two + "+" + three + " > " + four + "+" + five + "+" + six);
            System.out.println(one + two + three + " > " + (four + five + six));
        }
        else if(one + two + three == four + five + six){
            System.out.println(one + "+" + two + "+" + three + " = " + four + "+" + five + "+" + six);
            System.out.println(one + two + three + " = " + (four + five + six));
        }
        else if(one + two + three < four + five + six){
            System.out.println(one + "+" + two + "+" + three + " < " + four + "+" + five + "+" + six);
            System.out.println(one + two + three + " < " + (four + five + six));
        }



    }
}