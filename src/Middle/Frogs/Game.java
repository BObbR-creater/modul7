package Middle.Frogs;

import java.util.Scanner;

public class Game {
    Scanner scanner = new Scanner(System.in);
    static Scanner scan = new Scanner(System.in);

    // public int randomNum = (int) (Math.random() * 6) + 1;

    public String name1;
    public String name2;
    Frog frog = new Frog();

    public Game() {
        this.name1 = " ";
        this.name2 = " ";
    }


    public int ranNum() {
        int randomNum = (int) (Math.random() * 6) + 1;
        return randomNum;
    }

    public void plrs() {
        System.out.println("Player number 1 what`s your name? ");
        this.name1 = scan.nextLine();

        System.out.println("Player number 2 what`s your name? ");
        this.name2 = scan.nextLine();

        System.out.println("Hi " + name1 + " and " + name2 + ", good luck!");

        System.out.println(" ");
    }

   /* public void play() {
        System.out.println("Attempt " + this.name1);
        System.out.println("1 - Throw the dice, 2 - Quit the game");
        int startGame = scanner.nextInt();

        while (startGame != 2) {
            if (startGame == 1) {
                System.out.println(this.name1 + " you rolled a - " + randomNum);
                frog.addJumps(randomNum);
                System.out.println(name1 + " прыгнул всего - " + frog.getJumpСount() + " раз(а)");
                break;
            } else if (startGame == 2) {
                System.out.println("Game over");
                break;
            } else {
                System.out.println("Please check your selection and try again. ");
                System.out.println("1 - Throw the dice, 2 - Quit the game");
                startGame = scanner.nextInt();
            }
        }

        System.out.println("Attempt " + this.name2);
        System.out.println("1 - Throw the dice, 2 - Quit the game");
        startGame = scanner.nextInt();

        while (startGame != 2) {
            if (startGame == 1) {
                System.out.println(this.name2 + " you rolled a - " + randomNum);
                frog.addJumpsTwo(randomNum);
                System.out.println(name2 + " прыгнул всего - " + frog.getJumpСountTwo() + " раз(а)");
                break;
            } else if (startGame == 2) {
                System.out.println("Game over");
                break;
            } else {
                System.out.println("Please check your selection and try again. ");
                System.out.println("1 - Throw the dice, 2 - Quit the game");
                startGame = scanner.nextInt();
            }


        }
    }*/


    public void attemptsPlayer1() {
        System.out.println("Attempt " + this.name1);
        System.out.println("1 - Throw the dice, 2 - Quit the game");
        int startGame = scanner.nextInt();

        while (startGame != 2) {
            if (startGame == 1) {

                int currentRoll = ranNum();
                System.out.println(this.name1 + " you rolled a - " + currentRoll);
                frog.addJumps(currentRoll);
                System.out.println("Всего у " + name1 + " " + frog.getJumpСount() + " прыжка(ов)");
                System.out.println(" ");
                break;
            } else if (startGame == 2) {
                System.out.println("Game over");
                break;
            } else {
                System.out.println("Please check your selection and try again. ");
                System.out.println("1 - Throw the dice, 2 - Quit the game");
                startGame = scanner.nextInt();
            }
        }
    }

    public void attemptsPlayer2() {

        System.out.println("Attempt " + this.name2);
        System.out.println("1 - Throw the dice, 2 - Quit the game");
        int startGame = scanner.nextInt();

        while (startGame != 2) {
            if (startGame == 1) {

                int currentRoll = ranNum();
                System.out.println(this.name2 + " you rolled a - " + currentRoll);
                frog.addJumpsTwo(currentRoll);
                System.out.println("Всего у " + name2 + " " +frog.getJumpСountTwo() + " прыжка(ов)");
                break;
            } else if (startGame == 2) {
                System.out.println("Game over");
                break;
            } else {
                System.out.println("Please check your selection and try again. ");
                System.out.println("1 - Throw the dice, 2 - Quit the game");
                startGame = scanner.nextInt();
            }


        }
    }


    public void activeGame() {
        while (frog.getJumpСount() < 30 && frog.getJumpСountTwo() < 30) {
            attemptsPlayer1();
            if (frog.getJumpСount() >= 30) {
                System.out.println(name1 + " ты выйграл(а)!");
                break;
            }
            attemptsPlayer2();
            if (frog.getJumpСountTwo() >= 30) {
                System.out.println(name2 + " ты выйграл(а)!");
                break;
            }
        }
    }
}




