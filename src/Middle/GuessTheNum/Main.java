package Middle.GuessTheNum;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();

        System.out.println("Вам нужна игра с ограниченным количеством попыток?");
        System.out.println("1 - да, 0 - нет");
        int answer = scanner.nextInt();

        if (answer == 1) {
            game.Limited();
        } else if (answer == 0) {
            System.out.println("Попробуй угадать число от 1 до 10: ");
            while (game.UnLimited() == true) {
                game.UnLimited();
            }
        } else {
            System.out.println("Ошибка! Попробуйте ещё раз!");
            System.out.println("Вам нужна игра с ограниченным количеством попыток?");
            System.out.println("1 - да, 0 - нет");
            answer = scanner.nextInt();

        }
    }
}

