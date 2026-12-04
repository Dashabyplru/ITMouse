import java.util.Scanner;

public class GuessGame {
        public void startGame() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Сколько игроков вы хотите чтобы играло?");
            int peoples = scanner.nextInt();
            scanner.nextLine();
            Player[] players = new Player[peoples];
            for (int i = 0; i < players.length; i++) {
                System.out.println("Игрок " + (i+1) + " введите свое имя");
                Player p = new Player();
                players[i] = p;
                players[i].name = scanner.nextLine();

            }
            System.out.println("Я загадал число 1-5,а вы должны угадать");
            int number = (int) (Math.random() * 5);
            System.out.println(number);
            boolean a = true;
            while (a) {
                for (int k = 0; k < players.length; k++) {
                    players[k].guess();
                    if (players[k].num == number) {
                        System.out.println("У нас есть победитель!");
                        a = false;
                        break;


                    }
                    else {
                        System.out.println("Увы, победителей нет");
                    }
                }

            }
        }
}

