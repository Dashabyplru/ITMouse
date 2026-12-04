import java.util.Scanner;

class TaskA {
    public static void main(String[] args) {
        System.out.println("Введите любое одно число");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        System.out.println("Введите в какую степень возвести число");
        int power = scanner.nextInt();
        System.out.println("Введите три любых числа");
        double a = scanner.nextInt();
        double b = scanner.nextInt();
        double c = scanner.nextInt();
        step1(number);
        step2(number, power);
        step3(a, b, c);
    }
    static void step1(int number){
        if (number % 3 == 0){
            System.out.println("Число "+number+" делится на 3");
        }
         if (number % 2 == 0){
            System.out.println("Число "+number+" делится на 2");
        }
         if (number % 3 != 0 && number % 2 != 0){
            System.out.println("Число "+number+" не делится ни на 3, ни на 2");
        }
    }
    static void step2(int number, int power){
        System.out.println("Число "+number+" в "+power+" степени"+" = "+Math.pow(number, power));
    }
    static void step3(double a, double b, double c){
        if(a<b && a<c){
            System.out.println(a +" - самое маленькое число");
        }
        if(b<a && b<c){
            System.out.println(b +" - самое маленькое число");
        }
        if(c<a && c<b){
            System.out.println(c +" - самое маленькое число");
        }
    }

}

