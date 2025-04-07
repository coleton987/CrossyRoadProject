package app;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class MainWindow {

    @FXML
    VBox mainVbox;

    @FXML
    Pane pane;

    
    public void initialize(){
        
        Pane pane2 = new Pane();
        pane.getChildren().add(pane2);
        pane.setFocusTraversable(true);
        pane.setOnKeyPressed( e -> handleButtonPress(e));
        for (int row = 0; row < 8; row++) {
            
            for (int col = 0; col < 9; col++) {
                Rectangle rectangle = new Rectangle();
                rectangle.setWidth(80);
                rectangle.setHeight(80);
                rectangle.setX(col * 74 + 20);
                rectangle.setY(row * 74 + 20);
                Image image = new Image("/green.png");
                ImagePattern imagePattern = new ImagePattern(image);
                rectangle.setFill(imagePattern);
                pane2.getChildren().add(rectangle);
                
            }
            
        }
        Image image = new Image(getClass().getResourceAsStream("/Chicken.png"));
        ImageView imageView = new ImageView(image);
        imageView.setLayoutX(318);
        imageView.setLayoutY(394);
        
        pane.getChildren().add(imageView);
        
        
    }
    
    @FXML
    private void handleButtonPress(KeyEvent e){
        
        if (e.getCode() == KeyCode.W) {

        } else if (e.getCode() == KeyCode.A) {
            
        }
        
    }
}

