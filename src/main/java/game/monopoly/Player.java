package game.monopoly;

public class Player {
    protected int money = 2000;
    protected int networth = 1000;
    protected int position = 0;
    protected Tile CurrentTile;
    protected boolean playerTurn = false;
    protected boolean inJail = false;
    protected int turnsInJail = 0;
    protected String name;
    protected String[] properties = new String[15];


    public Player(String name) {
        this.name = name;
    }
    
}
