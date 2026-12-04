import java.util.Scanner;

public class TaskA {
    public static void main(String[] args) {
        // step1();
        // step3();
        // step7();
        //  step8();
        // step10();
        // step11();
        // step2();
          step4();
        // step5();
       // step6();
      //  step9();
       // step12();
    }

    static void step1() {
        for (int i = 10; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void step3() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любой день недели");
        String day = scanner.nextLine();
        switch (day) {
            case "Понедельник":
                System.out.println("Monday");
                break;
            case "Вторник":
                System.out.println("Tuesday");
                break;
            case "Среда":
                System.out.println("Wednesday");
                break;
            case "Четверг":
                System.out.println("Thursday");
                break;
            case "Пятница":
                System.out.println("Friday");
                break;
            case "Суббота":
                System.out.println("Saturday");
                break;
            case "Воскресенье":
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Нет такого дня");
        }
    }

    static void step7() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любое натуральное! число");
        if (scanner.hasNextInt()) {
            int num = scanner.nextInt();
            System.out.println("Делителями числа " + num + " являются ");
            for (int i = num; i > 0; i--) {
                int b = num % i;
                if (b == 0) {
                    System.out.print(i + " , ");
                }
            }
        } else {
            System.out.println("Ошибка. Введено не число");
        }
    }

    static void step8() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число, по которому нужно составить таблицу умножения");
        int num = scanner.nextInt();
        for (int i = 0; i <= 10; i++) {
            int b = num * i;
            System.out.println(num + " * " + i + " = " + b);
        }
    }

    static void step10() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сумму вклада");
        float money = scanner.nextInt();
        System.out.println("!!!");
        int month = scanner.nextInt();
        for (int i = month; i >= 1; i--) {
            float b = (money / 100) * 7;
            money = money + b;
            System.out.println("Ваша итоговая сумма вклада за " + month + "месяц(а)" + " = " + money);
        }
    }

    static void step11() {
        Scanner scanner = new Scanner(System.in);
        int i = 11;
        int j = 11;
        for (int a = 1; a < i; a++) {
            for (int b = 1; b < j; b++) {

                System.out.printf("%3d", a * b);
            }
            System.out.println();
        }
    }

    static void step2() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любое число");
        double max = scanner.nextInt();
        double a = Math.sqrt(max);
        System.out.println(a);
        double col = Math.round(a);
        System.out.println(col);
        double row = col;
        for (double i = col; i > 0; i--) {
            for (double j = row; j > 0; j--) {
                System.out.print(max + " ");
                max--;
            }
            System.out.println();
        }
    }

    static void step4() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любое число");
        int num = scanner.nextInt();
        int n = 0;
        int a;
        do {
            n++;
             a = num % 10;
            num/=10;
            System.out.println(num);
            System.out.println(a);

        }
        while (num > 0);
        System.out.println(n + " numbers");
}

    static void step5() {
        for (int i = 1000; i <= 9999; i += 3) {
            System.out.println(i + " ");
        }
    }

    static void step6() {
        int num = 0;
        int n = 1;
        do {
            num++;
            System.out.println(n);
            n+=2;
        }
        while (num != 55);
            System.out.println("Все!");

    }
    static void step9(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите а и b");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int num;
        do{
            int c = a * b;
            System.out.println(a + " * " + b +" = " + c);
            System.out.println("это число проверяется в while");
             num = scanner.nextInt();
        }
        while(num != 1);
    }
    static void step12() {
        Scanner scanner = new Scanner(System.in);
        int a = (int) (Math.random() * 10);
        while (true) {
            System.out.println("Введите любое число");
            int b = scanner.nextInt();
            if (b > a) {
                System.out.println("Много");
            } else if (b < a) {
                    System.out.println("Мало");
                }
                else {
                    System.out.println("Вы угадали!");
                    break;
                }
            }
        }
    }


