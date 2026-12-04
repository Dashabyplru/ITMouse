import javafx.print.Collation;

import java.util.Scanner;
import java.util.Arrays;

 public class TaskA {
    public static void main(String[] args){
       // step1();
        step2();
       // bubbleSort();
        // rand();
       // quarter();
    }
    static void step1(){
        int[]mas = {1,3,5,7,9,11,13,15,17,19,21};
        int index1 = 0;
        int index2 = 5;
        Arrays.fill(mas,index1,index2,111);
            for(int j = 0;j<mas.length;j++){
                System.out.printf("%3d",mas[j]);
                System.out.print(" ");
            }
        }
    static void step2() {
        int[] a = {5, 4, 3, 0, 6, 0, 0, 5, 6, 0, 25, 0, 8, 7, 3, 0, 1, 1, 0, 6, 4};
        int r = a.length;
        int num;
        int count = 0;
        for(int i = 0;i < r - 1;i++) {
            for (int j = 0; j < r - 1; j++) {
                if (a[j] == count) {
                    num = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = num;
                }
            }
        }

        for (int k = 0; k < r; k++) {
            System.out.printf("%3d", a[k]);
        }
    }
    static void bubbleSort(){
        int[] a = {80,44,21,86,35,24,63,69,26,63,57,38,19,5,32};
        int r = a.length;
        int num;
        for(int i = 0;i < r - 1;i++) {
            for (int j = 0; j < r - 1; j++) {
                if (a[j] > a[j + 1]) {
                    num = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = num;
                }
            }
        }
        for (int k = 0; k < r; k++) {
            System.out.printf("%3d", a[k]);
        }
    }
    static void rand(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любое число");
        int b = scanner.nextInt();
        int a = (int)(Math.random()*b);
        System.out.println("Число с промежутка[0,"+b+"]"+" = "+a);
    }
    static void quarter(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите x,y");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        if(x==0 && y==0){
            System.out.println("Координата находится на нулевой точке");
        }
        else if(y==0){
            System.out.println("Координата находится на оси ординат");
        }
        else if ( x== 0){
            System.out.println("Координата находится на оси обцисс");
        }
        else if (x>0 && y>0){
            System.out.println("Координата находится в 1 четверти");
        }
        else if(x<0 && y>0){
            System.out.println("Координата находится во 2 четверти");
        }
        else if(x<0 && y < 0){
            System.out.println("Координата находится в 3 четверти");
        }
        else if(x>0 && y<0){
            System.out.println("Координата находится в 4 четверти");
        }
    }
    }

