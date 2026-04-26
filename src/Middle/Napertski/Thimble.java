package Middle.Napertski;

public class Thimble {


    public int showNumberThimble() {
        int number = (int) (Math.random() * 3) + 1;
        System.out.println("Это было число - " + number);
        return number;
    }

}
