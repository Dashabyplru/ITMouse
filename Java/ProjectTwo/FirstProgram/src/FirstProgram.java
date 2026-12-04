import java.util.Scanner;

public class FirstProgram {
    public static void main(String[] args)
    /* {
        System.out.println("Введите а");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if(a>9){
            int x = a + 8;
            System.out.println(x);
        }
        else{
            int x = a + 8;
            System.out.println(x);
        }
        } */ {
        System.out.println("Введите x");
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        if (x < 0) {
            int y = 1;
            System.out.println(y);
        } else if (x == 0) {
            int y = 0;
            System.out.println(y);
        } else if (x > 0) {
            int y = -1;
            System.out.println(y);
        }
        if(x >= 0){

        }

    }

}

