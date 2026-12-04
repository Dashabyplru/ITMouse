import java.util.Scanner;

public class TaskA {
    public static void main(String[] args){
        // step1();
        // step2();
       // step3();
          // step4();
           // step5();
          // step6();
          step7();
        }
/*   static void step1(){
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        while (scanner.hasNextInt()){
            int x = scanner.nextInt();
            count +=x;
        }
        System.out.println(count);

    } */
    /* static void step2() {
        Scanner scanner = new Scanner(System.in);
        int max = Integer.MIN_VALUE;
        while (scanner.hasNextInt()) {
            int x = scanner.nextInt();
            if( max < x ){
                max = x;}
        }
        System.out.println(max+" - самое большое число");
    } */
    /* static void step3() {
         Scanner scanner = new Scanner(System.in);
         System.out.println("Введите сколько строк вы хотите видеть в прямоугольнике");
         int row = scanner.nextInt();
         System.out.println("Введите сколько столбцов вы хотите видеть в прямоугольнике");
         int col = scanner.nextInt();
         int m = 0;
         int n = 0;
         while (m < row) {
             int a = 0;
             while (a < col) {
                 System.out.print(a);
                 a++;

        }    System.out.println();
             m++;
     }
     } *
     /* static void step4() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Сколько нужно до страта");
            int num = scanner.nextInt();
            while (num >= 0 ){
                System.out.println("До старта: " + num);
                if (num == 0){
                    System.out.println("Поехали!");
                }
                num--;
            }

        } */
         /* static void step5() {
             Scanner scanner = new Scanner(System.in);
             System.out.println("До какого числа должны считаться числа Фибоначчи");
             int n = scanner.nextInt();
             int num = 0;
             int num1 = 1;
             while (true) {
                 int num2 = num + num1;
                 if (num2 > n) {
                     break;
                 }
                 num = num1;
                 num1 = num2;
                 System.out.print(num2 + " , ");
                 }
             } */

         static void step6() {
             Scanner scanner = new Scanner(System.in);
             System.out.println("Введите а и b");
             int a = scanner.nextInt();
             int b = scanner.nextInt();
             while (a != b){
                 if (a > b){
                     a = a - b;
                 }
                  else{
                     b = b - a;
                  }
            }
             System.out.println(a + " - a");
        }


         static void step7() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите x и y");
            int x = scanner.nextInt();
            int y = scanner.nextInt();
             int a;
             if (x > y) {
                 a = x;
             }
             else {
                 a = y;
             }
             while (a%x + a%y > 0){
                 a = a + 1;
             }
             System.out.println(a);
         }
}






