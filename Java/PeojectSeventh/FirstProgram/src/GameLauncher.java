import java.util.Scanner;
public class GameLauncher {
    public static void main(String[] args) {
        GuessGame guessGame = new GuessGame();
        guessGame.startGame();
    }
/*public class GuessGame {
    Player p;
    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Сколько игроков вы хотите чтобы играло?");
        int peoples = scanner.nextInt();
        Player[] players = new Player[peoples];
        for (int i = 1; i <= players.length; i++) {
            System.out.println("Игрок" + i + " введите свое имя");
            p = new Player();
            p.name = scanner.nextLine();
        }
        System.out.println("Я загадал число 1-9,а вы должны угадать");
        int num = (int) (Math.random() * 9);
        while (true) {
            for(int k = 0;k< players.length;k++) {
        if (p.num == num) {
                System.out.println("У нас есть победитель!");
                break;
        }
        else {
                System.out.println("Увы, победителей нет");
                }
            }
        }
    }
}
public class Player {
        int num;
        String name;
        public void guess() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Игрок" + 1 + " введите свое число");
            int num = scanner.nextInt();
        }
    }*/
}


