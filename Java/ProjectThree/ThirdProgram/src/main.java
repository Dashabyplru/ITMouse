import java.util.Scanner;

public class main {
    public static void main(String[] args){
        step3();
    }
    static void step3() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сколько строк вы хотите видеть в прямоугольнике");
        int row = scanner.nextInt();
        System.out.println("Введите сколько столбцов вы хотите видеть в прямоугольнике");
        int col = scanner.nextInt();
        int n = 0;
        int m = 0;
        while( m < row){
            int a = 0;
            while( n < col){
                System.out.print(a);
                System.out.print(a);
                System.out.print(a);
                a++;
                n++;
            m++;
            System.out.println();
            }
        }
    }
}
