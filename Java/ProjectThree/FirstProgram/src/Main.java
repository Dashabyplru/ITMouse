import java.util.Scanner;

public class Main {
   public static void main(String[] args){
        System.out.println("Введите 4 значное число");
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        int four = count % 10;
        count /= 10;
        int three = count % 10;
        count /= 10;
        int two = count % 10;
        count /= 10;
        int one = count % 10;
       if (one > two && one > three && one > four){
           System.out.println(one+" - самое большое число ");
       }
       if (two > one && two > three && two > four){
           System.out.println(two+" - самое большое число ");
       }
       if (three > one && three > two && three > four){
           System.out.println(three+" - самое большое число ");
       }
       if (four > two && four > three && four > one){
           System.out.println(four+" - самое большое число ");
       }







   }
}