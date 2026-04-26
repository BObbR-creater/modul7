package Middle.Napertski;

public class Player {

    private int winCounter = 0;

    public void increaseWinCounter() {
        System.out.println("Вы угадали, получите балл!");
        winCounter++;
        System.out.println("Всего баллов - " + winCounter);
        System.out.println(" ");
    }

    public int getWinCounter() {
        return winCounter;
    }


}
