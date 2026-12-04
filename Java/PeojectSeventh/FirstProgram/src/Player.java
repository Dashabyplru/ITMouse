import java.util.Scanner;

public class Player {
    int num;
    String name;

    public void guess() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Игрок " + this.name + " введите свое число");
        this.num = scanner.nextInt();
            }
        }




