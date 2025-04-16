package app;

import app.model.Row;
import app.model.Update;
import app.model.World;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import javafx.util.Duration;

public class MainWindow implements Update{

    @FXML
    VBox mainVbox;

    @FXML
    Pane pane;

    
    Pane gamePane = new Pane();
    Timeline timeline = new Timeline();
    Boolean working = false;
    
    public void initialize(){
        // make pane
        World.getInstance().setView(this);
        
        pane.getChildren().add(gamePane);
        pane.setFocusTraversable(true);
        pane.setOnKeyPressed( e -> handleButtonPress(e));
        // render the board
        update();
    }

    public void update(){
        World w = World.getInstance();
        gamePane.getChildren().clear();
        // make a rectangle for each row there is
        for (Row row: w.getGameRow()) {
            
            for (int col = 0; col < 9; col++) {
                Rectangle rectangle = new Rectangle();
                rectangle.setWidth(75);
                rectangle.setHeight(row.getHeight());
                rectangle.setX(col * 74 + 20);
                rectangle.setY(row.getY());
                // make it a tile image or a bush image depending on which one it is

                Image image = new Image(row.getImage()[col]);
                ImagePattern tile = new ImagePattern(image);
                
                
                rectangle.setFill(tile);
                gamePane.getChildren().add(rectangle);
            }
        }
        // make the chicken and place it in the right place
        Image image = new Image(getClass().getResourceAsStream("/Images/Chicken.png"));
        ImageView chickenJockey = new ImageView(image);
        chickenJockey.setLayoutX(w.getChickenJockey().getX());
        chickenJockey.setLayoutY(w.getChickenJockey().getY());
        gamePane.getChildren().add(chickenJockey);
    }
    
    @FXML
private void handleButtonPress(KeyEvent e) {
    World w = World.getInstance();
    
    // on keyboard press check if WASD was pressed and if so set move appropriately
    if (working == false){
        working = true;
        final String move;
        
        if (e.getCode() == KeyCode.W) {
            if (w.getChickenJockey().getY() < 400 && !w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() - 1)){
                move = "mapUp";  
            }else if ( !w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() - 1)){
                move = "chickenUp";
            } else {
                move = null;
            }
            
        } else if (e.getCode() == KeyCode.A && w.getChickenJockey().getX() > 74 && !w.isbush(w.getChickenJockey().getXCords() -1, w.getChickenJockey().getYCords())) {
            move = "left";
        } else if (e.getCode() == KeyCode.D && w.getChickenJockey().getX() < 600 && !w.isbush(w.getChickenJockey().getXCords() + 1 , w.getChickenJockey().getYCords())) {
            move = "right";
        }else if (e.getCode() == KeyCode.S && w.getChickenJockey().getY() < 540 && !w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() + 1)) {
            move = "down";
        }else {
            move = null;
        }
        
        
        final String finalMove = move;
        // make the animation of the chicken moving based on what button was pressed
        timeline.getKeyFrames().clear();
        timeline.getKeyFrames().add(new KeyFrame(Duration.millis(100),
            event -> w.moveChicken(e, finalMove)));
        e.consume();
        timeline.setCycleCount(5);
        timeline.play();
        timeline.setOnFinished(event -> working = false); 
    }
}
        
    
        
        
        

}

