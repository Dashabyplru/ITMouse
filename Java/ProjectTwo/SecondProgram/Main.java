import java.util.Scanner;
 class TaskA {
     public static void main(String[] args) {
        System.out.println("Введите a b c");
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextInt();
        double b = scanner.nextInt();
        double c = scanner.nextInt();
        step1(a, b, c);
    }

     static void step1(double a, double b, double c) {
        double D = (b * b - 4 * a * c);

        if (D > 0)
        {
            if (D == 0)
            {
                double x = -b / (2 * a);
                System.out.println("x= "+x);
            }
            else
            {
            double x = (-b - Math.sqrt(1*D)) / (2 * a);
            double x1 = (-b + Math.sqrt(1*D)) / (2 * a);
            System.out.println("x= " + x + ",x1= " + x1);
        }
        }

         else
         {
            System.out.println("Нет корней!");
        }
    }
}