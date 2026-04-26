package Middle.RockScissorsPaper;

import java.util.Scanner;

public class GameOne {

    public int RanObj() {
        int numObj = (int) (Math.random() * 3);
        return numObj;
    }

    Scanner scanner = new Scanner(System.in);
    private int choose;
    private int computer;

    public void ChoosePlayer() {
        System.out.println("Выберите камень(0), ножницы(1) или бумагу(2): ");
        choose = scanner.nextInt();
        computer = RanObj();
        checkWin();
    }

    public boolean checkWin() {
        if (choose == computer) {
            System.out.println("Ничья");
            return true;
        } else if (choose == 0 && computer == 1) {
            System.out.println("Ты выйграл! ");
            return true;
        } else if (choose == 1 && computer == 2) {
            System.out.println("Ты выйграл! ");
            return true;
        } else if (choose == 2 && computer == 0) {
            System.out.println("Ты выйграл! ");
            return true;
        } else if (choose == 1 && computer == 0) {
            System.out.println("Ты проиграл! ");
            return true;
        } else if (choose == 2 && computer == 1) {
            System.out.println("Ты проиграл! ");
            return true;
        } else if (choose == 0 && computer == 2) {
            System.out.println("Ты проиграл! ");
            return true;
        } else {
            System.out.println("Ошибка!!! ");
        }
        return false;
    }
}

