import java.util.Scanner;

public class TaskA {
    public static void main(String[] args) {
        //step1();
        //chessBoard();
         /* Scanner console = new Scanner(System.in);
        System.out.println("ведите любое число");
        int n = console.nextInt();
        int [][]mass = step2(n);
        printArray(mass); */
        // step8();
        //step5();
        // step6();
         step7();
    }

    static void step1() {
        int max = 1;
        int row = 5;
        int col = row;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("%3d", max);
                max++;
            }
            System.out.println();
        }
    }

    static void chessBoard() {
        String w = "W";
        String b = "B";
        String[][] name = {{b}, {w}};
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                if ((j + i) % 2 == 1) {
                    System.out.print(b + " ");
                } else {
                    System.out.print(w + " ");
                }
            }
            System.out.println();
        }
    }

    static int[][] step2(int n) {
        int[][] mas = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                mas[i][j] = (int) (Math.random() * 120);
                System.out.println(mas[i][j]);
            }
            System.out.println();
        }
        return mas;
    }

    static void printArray(int[][] mass) {
        for (int i = 0; i < mass.length; i++) {
            for (int j = 0; j < mass.length; j++) {
                System.out.printf("%3d", mass[i][j]);
            }
            System.out.println();
        }
    }

    static void step8() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 10 любых слов");
        String one = scanner.nextLine();
        String two = scanner.nextLine();
        String three = scanner.nextLine();
        String four = scanner.nextLine();
        String five = scanner.nextLine();
        String six = scanner.nextLine();
        String seven = scanner.nextLine();
        String eight = scanner.nextLine();
        String nine = scanner.nextLine();
        String ten = scanner.nextLine();
        String[] b = {ten, nine, eight, seven, six, five, four, three, two, one};
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }
    }

    static void step5() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 10 любых чисел");
        int one = scanner.nextInt();
        int two = scanner.nextInt();
        int three = scanner.nextInt();
        int four = scanner.nextInt();
        int five = scanner.nextInt();
        int six = scanner.nextInt();
        int seven = scanner.nextInt();
        int eight = scanner.nextInt();
        int nine = scanner.nextInt();
        int ten = scanner.nextInt();
        int[] b = {one, two, three, four, five, six, seven, eight, nine, ten};
        int min = b[0];
        int max = b[0];
        for (int a = 0; a < b.length; a++) {
            if (min > b[a]){
                min = b[a];
            }
            if (max < b[a]){
                max = b[a];
            }
        }
        System.out.println("Самое маленькое число - " + min);
        System.out.println("Самое большое число - "+max);
    }
    

    static void step6() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 10 любых чисел");
        int one = scanner.nextInt();
        int two = scanner.nextInt();
        int three = scanner.nextInt();
        int four = scanner.nextInt();
        int five = scanner.nextInt();
        int six = scanner.nextInt();
        int seven = scanner.nextInt();
        int eight = scanner.nextInt();
        int nine = scanner.nextInt();
        int ten = scanner.nextInt();
        int[] b = {ten, nine, eight, seven, six, five, four, three, two, one};
        double sqrt = (one + two + three + four + five + six + seven + eight + nine + ten) / 10;
        System.out.println(sqrt);
        for (int a = 0; a < 10; a++) {
            if (b[a] > sqrt) {
                System.out.println(b[a]);
            }
        }
    }

   static void step7() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 10 любых чисел");
        int one = scanner.nextInt();
        int two = scanner.nextInt();
        int three = scanner.nextInt();
        int four = scanner.nextInt();
        int five = scanner.nextInt();
        int six = scanner.nextInt();
        int seven = scanner.nextInt();
        int eight = scanner.nextInt();
        int nine = scanner.nextInt();
        int ten = scanner.nextInt();
        int[] b = {one,two,three,four,five,six,seven,eight,nine,ten};
        int index = 0;
        int min = b[0];
        for (int a = 0; a < b.length; a++) {
            if ( b[a] < min) {
                index = a;
                min = b[a];
            }
        }
       System.out.println("Индекс самого маленького числа - " + index);
   }
}



