package game.monopoly;

import java.util.ArrayList;

import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.scene.image.ImageView;
import javafx.geometry.Rectangle2D;

import com.almasb.fxgl.app.scene.FXGLScene;
import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;

import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.paint.Color;

import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.Spawns;
import com.almasb.fxgl.input.Input;
import com.almasb.fxgl.input.UserAction;
import com.almasb.fxgl.texture.Texture;
import com.almasb.fxgl.time.TimerAction;

import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import scala.concurrent.duration.Duration;

import java.util.Map;

import com.sun.javafx.fxml.builder.JavaFXSceneBuilder;

public class GameApp extends GameApplication{
    @Override
    protected void initSettings(GameSettings settings) {
        settings.setTitle("Monopoly FXGL");
        settings.setWidth(1920); // temporary safe value
        settings.setHeight(1080);
        settings.setFullScreenAllowed(true);
        
        
    }
    
    protected static boolean isGameOver = false;
    public Player player1, player2, player3, player4;
    protected int turn;
    protected boolean canRoll = true;
    protected int rolled;
    public Texture diceTexture;
    public Entity diceEntity;
    
    
    public ArrayList<Player> players = new ArrayList<Player>();
    


    protected static Board board = new Board();
    
    public int rollDice() {
        Dice dice = new Dice();
        int roll = dice.roll();
        System.out.println(players.get(turn).name + " rolled a " + roll);
        
        players.get(turn).position += roll;
        if (players.get(turn).position >= 40) {
            players.get(turn).position %= 40;
            players.get(turn).money += 200;
            System.out.println(players.get(turn).name + " passed Start and collected $200!");
}
        if (roll == 6){
                players.get(turn).playerTurn = true;
                
            } else{
                players.get(turn).playerTurn = false;
                turn = (turn + 1) % players.size();
            }
             
        return roll;
    }
    public void start(int turn) {
        
        if (isGameOver || players.size() == 0 || turn >= players.size()) return;
    
        Player currPlayer = players.get(turn);
        currPlayer.playerTurn = true;
        
        
    
        // Win condition
        if (currPlayer.networth >= 5000) {
            isGameOver = true;
            System.out.println(currPlayer.name + " has won the game!");
            for(int i=0; i < players.size(); i++) {
                System.out.println(players.get(turn).name+" has networth: "+players.get(turn).networth);
            }
            
            return;
        }
    
        // Loss condition
        if (currPlayer.money < -1000) {
            System.out.println(currPlayer.name + " is bankrupt and out of the game.");
            players.remove(currPlayer);
            if (players.size() == 1) {
                isGameOver = true;
                System.out.println(players.get(0).name + " is the last one standing!");
                
            } else {
                start(turn); // re-run for same index since list shifted
            }
            return;
        }
    
        // Jail logic
        if (currPlayer.inJail == true) {
            currPlayer.turnsInJail++;
            
            if (currPlayer.turnsInJail >= 3) {
                currPlayer.inJail = false;
                
                currPlayer.turnsInJail = 0;
            } else {
                System.out.println(currPlayer.name + " is in jail. Turn skipped.");
                start((turn + 1) % players.size());
                return;
            }
        }
    
        if (!isGameOver && currPlayer.playerTurn == true && currPlayer.inJail == false && currPlayer.money > -1000 && currPlayer.networth < 10000 && players.size() > 1) {
            
            int roll = rollDice();
            this.turn = (turn + 1) % players.size();
            
            board.tiles[currPlayer.position].active = true;
            if (board.tiles[currPlayer.position].active == true) {
                if (board.tiles[currPlayer.position].name == "Mystery") {
                    mystery(currPlayer);
                }
                if (board.tiles[currPlayer.position].name == "Jail") {
                    currPlayer.inJail = true;
                    System.out.println(currPlayer.name + " has been sent to jail.");
                }
                if (board.tiles[currPlayer.position].name == "Auction") {
                    
                }
                if (board.tiles[currPlayer.position].isSold == false) {
                    if (board.tiles[currPlayer.position].owner == null) {
                        System.out.println(currPlayer.name + " bought " + board.tiles[currPlayer.position].name + " for $" + board.tiles[currPlayer.position].cost + ".");
                        currPlayer.networth += board.tiles[currPlayer.position].cost;
                        board.tiles[currPlayer.position].owner = currPlayer;
                        board.tiles[currPlayer.position].isSold = true;
                    
                    } 
                }
                else {
                    if (board.tiles[currPlayer.position].owner != currPlayer) {
                        System.out.println(currPlayer.name + " paid $" + board.tiles[currPlayer.position].rent + " to " + board.tiles[currPlayer.position].owner.name + ".");
                        currPlayer.networth -= board.tiles[currPlayer.position].rent;
                        board.tiles[currPlayer.position].owner.networth += board.tiles[currPlayer.position].rent;
                    }
                }
        }}
        
    }
        
        
        
        
    

    protected void mystery(Player mysteryPlayer){
        int number = (int) (Math.random() * 4) + 1;
        

        if (number == 1){
            mysteryPlayer.position = 34;
            System.out.println(mysteryPlayer.name + " has moved to " + board.tiles[34].name);
        }

        if (number == 2){
            mysteryPlayer.money += 300;
            System.out.println(mysteryPlayer.name + " won a lottery! ");
        }

        if (number == 3){
            mysteryPlayer.money -= 200;
            System.out.println(mysteryPlayer.name + " paid the $200 to the bank! ");
        }

        if (number == 4){
            mysteryPlayer.money -= 100;
            System.out.println(mysteryPlayer.name + " caught allergy and paid $100 to the hospital. ");
        }
    }
    
    //GUI

    public enum EntityType{
        PLAYER,
        TILE,
        DICE,
        PROPERTY,
        BOARD
    }

    public class MonopolyFactory implements EntityFactory {
        

    @Spawns("PLAYER1")
    public Entity player1(SpawnData data) {
        Texture texture = FXGL.texture("player_blue.png", 80, 80);
        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetX(5);
        shadow.setOffsetY(5);
        shadow.setColor(Color.rgb(0, 0, 0, 0.7));
        
    texture.setEffect(shadow);
        return FXGL.entityBuilder(data)
                .type(GameApp.EntityType.PLAYER)
                .viewWithBBox(texture)
                .zIndex(10)
                .build();
    }

    @Spawns("PLAYER2")
    public Entity player2(SpawnData data) {
        Texture texture = FXGL.texture("player_red.png", 80, 80);
        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetX(5);
        shadow.setOffsetY(5);
        shadow.setColor(Color.rgb(0, 0, 0, 0.7));
        
    texture.setEffect(shadow);
        return FXGL.entityBuilder(data)
                .type(GameApp.EntityType.PLAYER)
                .viewWithBBox(texture)
                .zIndex(10)
                .build();
    }

    @Spawns("PLAYER3")
    public Entity player3(SpawnData data) {
        Texture texture = FXGL.texture("player_green.png", 80, 80);
        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetX(5);
        shadow.setOffsetY(5);
        shadow.setColor(Color.rgb(0, 0, 0, 0.7));
        
    texture.setEffect(shadow);
        return FXGL.entityBuilder(data)
                .type(GameApp.EntityType.PLAYER)
                .viewWithBBox(texture)
                .zIndex(10)
                .build();
    }

    @Spawns("PLAYER4")
    public Entity PLAYER4(SpawnData data) {
        Texture texture = FXGL.texture("player_yellow.png", 80, 80);
        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetX(5);
        shadow.setOffsetY(5);
        shadow.setColor(Color.rgb(0, 0, 0, 0.7));
        
    texture.setEffect(shadow);
        return FXGL.entityBuilder(data)
                .type(GameApp.EntityType.PLAYER)
                .viewWithBBox(texture)
                .zIndex(10)
                .build();
    }

    
}

private void animatePlayer(Runnable afterAnimation) {
    final int[] count = {0}; // animation frame counter
    
}
private void animateDice(Runnable afterAnimation) {
    final int[] count = {0};
    final int maxFrames = 12;

    final TimerAction[] timerRef = new TimerAction[1]; // mutable container

    timerRef[0] = FXGL.getGameTimer().runAtInterval(() -> {
        int roll = FXGL.random(1, 6);
        diceEntity.getViewComponent().clearChildren();
        diceEntity.getViewComponent().addChild(FXGL.texture("d" + roll + ".png", 64, 64));

        count[0]++;
        if (count[0] >= maxFrames) {
            timerRef[0].expire(); // ✅ now it actually works

            int finalRoll = FXGL.random(1, 6);
            diceEntity.getViewComponent().clearChildren();
            diceEntity.getViewComponent().addChild(FXGL.texture("d" + finalRoll + ".png", 64, 64));

            System.out.println("🎲 Final roll: " + finalRoll);
            rolled = finalRoll;
            afterAnimation.run();
        }
    }, javafx.util.Duration.seconds(0.1));
}


    
    @Override
    protected void initGame() {
        
        player1 = new Player("Alice");
        player2 = new Player("Bob");
        player3 = new Player("Charlie");
        player4 = new Player("Diana");

        players.add(player1);
        players.add(player2);
        players.add(player3);
        players.add(player4);

        int width = FXGL.getAppWidth();   // current width
        int height = FXGL.getAppHeight();   // current height

        Texture board = FXGL.texture("board.png");

        //scale to screen size
        board.setFitWidth(FXGL.getAppWidth());
        board.setFitHeight(FXGL.getAppHeight());
        board.setViewOrder(1000); // Lower = behind, Higher = in front

        FXGL.getGameScene().getContentRoot().getChildren().add(board);




        

        FXGL.getGameWorld().addEntityFactory(new MonopolyFactory());
        // Spawn a player token 
        FXGL.spawn("PLAYER1", 100, 730);
        FXGL.spawn("PLAYER2", 120, 900);
        FXGL.spawn("PLAYER3", 140, 900);
        FXGL.spawn("PLAYER4", 160, 900);

        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetX(5);
        shadow.setOffsetY(5);
        shadow.setColor(Color.rgb(0, 0, 0, 1));

        // spawn a dice image
        
        diceTexture = FXGL.texture("d1.png", 64, 64);
        diceTexture.setEffect(shadow);

        diceEntity = FXGL.entityBuilder()
                .view(diceTexture)
                .at(300, 300)
                .zIndex(10)
                .buildAndAttach();

        
        
        

        

     
}





@Override
protected void initInput() {
    FXGL.getInput().addAction(new UserAction("Roll Dice") {
        @Override
        protected void onActionBegin() {
            if (!isGameOver && players.size() > 0 && canRoll) {
                System.out.println(players.get(turn).name + "'s turn to roll.");
                canRoll = false;
                animateDice(() ->{
                    start(turn); 
    
                    
                    if (!players.get(turn).playerTurn) {
                        turn = (turn + 1) % players.size();
                    }

                    canRoll = true; // SPACE can be pressed again
                });
                    
                
                
            }
        }
    }, KeyCode.SPACE);
}

    public static void main(String[] args) {
        launch(args); 
}
    
}