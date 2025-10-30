package game.monopoly;


public class Dice {
    protected int display;

    public int roll() {
        display = (int) (Math.random() * 6) + 1;
        return display;
    }
}
