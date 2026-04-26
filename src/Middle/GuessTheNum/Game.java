package Middle.GuessTheNum;

import java.util.Scanner;

public class Game {

    Scanner scanner = new Scanner(System.in);
    private static int number = (int) (Math.random() * 10) + 1;

    public int Win() {
        System.out.println("Молодец, ты угадал");
        System.out.println("Это было число - " + number);
        return 0;

    }

    public void Limited() {

        System.out.println("Введи кол-во попыток, чтобы угадать число: ");
        int quantity = scanner.nextInt();

        System.out.println("Попробуй угадать число от 1 до 10: ");

        for (int i = 0; i < quantity; i++) {

            int Try = scanner.nextInt();

            if (Try == number) {
                Win();
                break;
            } else {
                System.out.println("Не угадал, пробуй еще раз! ");
            }
        }
        System.out.println("Это было число - " + number);

    }

    public boolean UnLimited() {


        int Try = scanner.nextInt();

        if (Try == number) {
            Win();
            return false;
        } else {
            System.out.println("Не угадал, пробуй еще раз! ");
            return true;
        }

    }


}