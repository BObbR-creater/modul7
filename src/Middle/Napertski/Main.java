package Middle.Napertski;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Thimble thimble = new Thimble();
        Player player = new Player();

        Scanner scanner = new Scanner(System.in);

        while (player.getWinCounter() < 3) {
            System.out.println("Введите номер наперстка: ");
            int answer = scanner.nextInt();
            int realNumber = thimble.showNumberThimble();

            if (answer == realNumber) {
                player.increaseWinCounter();

            } else {
                System.out.println("Не угадал! Пробуй снова");
                answer = scanner.nextInt();
                realNumber = thimble.showNumberThimble();
            }


        }
        System.out.println("Вы выйграли");
    }
}

