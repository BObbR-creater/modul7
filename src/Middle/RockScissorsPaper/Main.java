package Middle.RockScissorsPaper;
import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameOne game = new GameOne();
        System.out.println("Игра в камень, ножницы, бумага!");
        System.out.println("Делайте свой ход ");

        int repeat;
        do {
            game.ChoosePlayer();
            System.out.println("Повторить? - Да(1), нет(Any buton)");
            repeat = scanner.nextInt();
        } while (repeat == 1);

    }
}
