package game.monopoly;

public class Board {
    public Tile[] tiles = new Tile[40];

    public Board() {
        tiles[0] = new Tile("Start", 0, 0,null);
        tiles[1] = new Property("New York", 160, 16, null);
        tiles[2] = new Property("Tokyo", 560, 56,null);
        tiles[3] = new Property("London", 750, 75,null);
        tiles[4] = new Property("Paris", 630, 63,null);
        tiles[5] = new Property("Berlin", 240, 24,null);
        tiles[6] = new Property("Sydney", 450, 45,null);
        tiles[7] = new Property("Rome", 740, 74,null);
        tiles[8] = new Property("Toronto", 340, 34,null);
        tiles[9] = new Property("Madrid", 720, 72,null);
        tiles[10] = new Tile("Jail", 0, 0,null);
        tiles[11] = new Property("Dubai", 510, 51,null);
        tiles[12] = new Property("São Paulo", 140, 14,null);
        tiles[13] = new Property("Cape Town", 350, 35,null);
        tiles[14] = new Property("Singapore", 190, 19,null);
        tiles[15] = new Property("Shanghai", 690, 69,null);
        tiles[16] = new Property("Moscow", 650, 65,null);
        tiles[17] = new Property("Amsterdam", 590, 59,null);
        tiles[18] = new Property("Seoul", 150, 15,null);
        tiles[19] = new Property("Istanbul", 250, 25,null);
        tiles[20] = new Tile("Mystery", 0, 0,null);
        tiles[21] = new Property("Los Angeles", 170, 17,null);
        tiles[22] = new Property("Bangkok", 760, 76,null);
        tiles[23] = new Property("Mexico City", 290, 29,null);
        tiles[24] = new Property("Zurich", 200, 20,null);
        tiles[25] = new Property("Milan", 270, 27,null);
        tiles[26] = new Property("Vienna", 820, 82,null);
        tiles[27] = new Property("Prague", 430, 43,null);
        tiles[28] = new Property("Nairobi", 660, 66,null);
        tiles[29] = new Property("Kuala Lumpur", 120, 12,null);
        tiles[30] = new Tile("Auction", 0, 0,null);
        tiles[31] = new Property("Buenos Aires", 780, 78,null);
        tiles[32] = new Property("Helsinki", 670, 67,null);
        tiles[33] = new Property("Athens", 850, 85,null);
        tiles[34] = new Property("Vancouver", 830, 83,null);
        tiles[35] = new Property("Budapest", 730, 73,null);
        tiles[36] = new Property("Warsaw", 210, 21,null);
        tiles[37] = new Property("Jakarta", 470, 47,null);
        tiles[38] = new Property("Auckland", 310, 31,null);
        tiles[39] = new Property("Doha", 380, 38,null);
    }

    public void showBoard() {
        for (int i = 0; i < tiles.length; i++) {
            System.out.println(i + ": " + tiles[i].name);
        }
    }
}