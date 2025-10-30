package game.monopoly;

public class Property extends Tile {
    
    public Player owner;
    protected Property(String name, int cost, int rent, Player owner) {
        super(name, cost, rent, owner);
        this.name = name;
        this.cost = cost;
        this.rent = rent;
        this.owner = owner;
    }

    



}
