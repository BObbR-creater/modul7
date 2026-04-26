package Middle.Frogs;

public class Frog {

    private int jumpСount;
    private int jumpСountTwo;

    public Frog() {
        this.jumpСount = 0;
        this.jumpСountTwo = 0;
    }

    public void addJumps(int jumps) {
        this.jumpСount += jumps;
    }

    public int getJumpСount () {
        return jumpСount;
    }


    public void addJumpsTwo(int jumps) {
        this.jumpСountTwo += jumps;
    }

    public int getJumpСountTwo () {
        return jumpСountTwo;
    }
}
