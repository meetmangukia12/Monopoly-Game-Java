package game.monopoly;

public class Tile {
    protected boolean isSold = false;
    protected boolean active = false;
    protected String name;
    protected int cost;
    protected int rent;
    protected Player owner;

    public Tile(String name, int cost, int rent, Player owner) {
        this.name = name;
        this.cost = cost;
        this.rent = rent;
    }

}
