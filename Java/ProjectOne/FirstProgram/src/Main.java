import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
            System.out.println("Введи 3 любых чисел с клавиатуры");
            Scanner numbers = new Scanner(System.in);
            int num1 = numbers.nextInt();
            int num2 = numbers.nextInt();
            int num3 = numbers.nextInt();
            met2(num1, num2, num3);
    }
    /* {
        Scanner console = new Scanner(System.in);
        System.out.println("Введите ваше имя");
        String name=console.nextLine();
        System.out.println("Введите вашу фамилию");
        String surname=console.nextLine();
        System.out.println("Введите ваш возраст");
        int age = console.nextInt();
        System.out.println("Ваши данные: имя "+ name + ", фамилия "+ surname + ",ваш возраст "+age);
    } */
   /* {   System.out.println("Введи пять любых чисел с клавиатуры");
        Scanner numbers = new Scanner(System.in);
        int a = numbers.nextInt();
        int b = numbers.nextInt();
        int c = numbers.nextInt();
        int d = numbers.nextInt();
        int e = numbers.nextInt();
        System.out.println(a+b+c+d+e);} */
    public static void met2(int num1, int num2, int num3)
    {
        System.out.println(num1 + num2 + num3);
    }






}
