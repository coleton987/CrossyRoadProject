package app;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import app.model.Car;
import app.model.RoadRow;
import app.model.Row;
import app.model.Update;
import app.model.World;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import javafx.util.Duration;

public class MainWindow implements Update {

    // __________________________________
    // MUSIC

    @FXML
    private Button musicToggleButton;
   
    @FXML
    private Slider volumeSlider;
    private boolean isMusicPlaying = true;


    @FXML
    private void toggleMusic(ActionEvent event) {
        if (TitleScreen.getMediaPlayer() != null) {
            if (isMusicPlaying) {
                TitleScreen.getMediaPlayer().pause();
                musicToggleButton.setText("Music: OFF");
            } else {
                TitleScreen.getMediaPlayer().play();
                musicToggleButton.setText("Music: ON");
            }
            isMusicPlaying = !isMusicPlaying;
        }
        // Ensure game doesn't pause when toggling music
        gamePane.requestFocus();
    }

    @FXML
    private void onVolumeChanged(MouseEvent event) {
        TitleScreen.getMediaPlayer().setVolume(volumeSlider.getValue());
    }

    // __________________________________
    @FXML
    VBox mainVbox;

    @FXML
    Pane pane;

    @FXML
    Label scoreLabel;

    Pane gamePane = new Pane();
    Timeline timeline = new Timeline();
    Timeline timelinecars = new Timeline();
    Boolean working = false;
    boolean pauseAction = true;

    public void initialize(boolean cheatMode) {
        // make pane
        World.getInstance().setView(this);
        World w = World.getInstance();
        
        w.setCheatMode(cheatMode);
        pane.getChildren().add(gamePane);
        pane.setFocusTraversable(true);
        pane.setOnKeyPressed(e -> handleButtonPress(e));
        // render the board

        timelinecars.getKeyFrames().clear();
        timelinecars.getKeyFrames().add(new KeyFrame(Duration.millis(100),
                event -> w.moveObjects()));

        timelinecars.setCycleCount(Animation.INDEFINITE);
        timelinecars.play();

        scoreLabel.setText("Score: " + World.getInstance().getScore()); // <--- SCORE IMPLEMENTATION

        update();
    }

    public void update() {
        World w = World.getInstance();
        gamePane.getChildren().clear();
    
        scoreLabel.setText("Score " + w.getScore());

        // Places all rows and cars
        placeObjects(w);
        // If chicken dies display Game Over
        gameOverActions(w);
        // make the chicken and place it in the right place
        makeChickenImage(w);
        
        
        
    }

    private void makeChickenImage(World w) {
        Image image = new Image(getClass().getResourceAsStream(w.getChickenJockey().getImg()));
        ImageView chickenJockey = new ImageView(image);
        chickenJockey.setLayoutX(w.getChickenJockey().getX());
        chickenJockey.setLayoutY(w.getChickenJockey().getY());
        gamePane.getChildren().add(chickenJockey);
    }

    private void gameOverActions(World w) {
        if (w.getChickenJockey().getImg() == "/Images/Dead-Chicken.png"){
            timelinecars.pause();
            timeline.pause();
            gameOverImage();

            getGameOverButton();
        }
    }

    private void getGameOverButton() {
        Button button = new Button();
        button.setText("Try Again");
        button.setOnAction(e -> {
            try {
                World.getInstance().reset();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/TitleScreen.fxml"));
                Parent gameRoot = loader.load();
                Stage stage = (Stage) mainVbox.getScene().getWindow();
                stage.setScene(new Scene(gameRoot));
                stage.show();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        button.setLayoutX(110);
        button.setLayoutY(480);
        button.setMinWidth(500);
        button.setMinHeight(60);
        gamePane.getChildren().add(button);
        pauseAction = false;
    }

    private void gameOverImage() {
        Image image = new Image("Images/Game-Over.png");
        ImagePattern carimage = new ImagePattern(image);
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(450);
        rectangle.setHeight(350);
        rectangle.setLayoutX(125);
        rectangle.setLayoutY(125);   
        rectangle.setFill(carimage);
        gamePane.getChildren().add(rectangle);
    }

    private void placeObjects(World w) {
        for (Row row : w.getGameRow()) {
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
            if (row instanceof RoadRow) {
                RoadRow roadRow = (RoadRow) row;
                for (Car car : roadRow.getCars()) {
                    Image image = new Image("Images/White-Car.png");
                    ImagePattern carimage = new ImagePattern(image);
                    Rectangle rectangle = new Rectangle();
                    rectangle.setWidth(150);
                    rectangle.setHeight(150);
                    rectangle.setLayoutX(car.getX());
                    rectangle.setLayoutY(car.getY());
                    rectangle.setRotate((roadRow.getCarDirection() == 0) ? 90 : -90);
                    rectangle.setFill(carimage);
                    gamePane.getChildren().add(rectangle);
                }
            }
        }
    }

    @FXML
    private void handleButtonPress(KeyEvent e) {
        World w = World.getInstance();
        if (pauseAction){
        // on keyboard press check if WASD was pressed and if so set move appropriately
        if (working == false) {
            working = true;
            final String move;
            move = getKeyPress(e, w);

            // make the animation of the chicken moving based on what button was pressed
            AnimationOfMovement(e, w, move);
        }
        }
    }

    private String getKeyPress(KeyEvent e, World w) {
        final String move;
        if (e.getCode() == KeyCode.W) {
            if (w.getChickenJockey().getY() < 400
                    && !w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() - 1)) {
                move = "mapUp";
                w.incrementScore();
            } else if (!w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() - 1)) {
                move = "chickenUp";
            } else {
                move = null;
            }
        } else if (e.getCode() == KeyCode.A && w.getChickenJockey().getX() > 74
                && !w.isbush(w.getChickenJockey().getXCords() - 1, w.getChickenJockey().getYCords())) {
            move = "left";
        } else if (e.getCode() == KeyCode.D && w.getChickenJockey().getX() < 600
                && !w.isbush(w.getChickenJockey().getXCords() + 1, w.getChickenJockey().getYCords())) {
            move = "right";
        } else if (e.getCode() == KeyCode.S && w.getChickenJockey().getY() < 540
                && !w.isbush(w.getChickenJockey().getXCords(), w.getChickenJockey().getYCords() + 1)) {
            move = "down";
        } else {
            move = null;
        }
        return move;
    }

    private void AnimationOfMovement(KeyEvent e, World w, final String move) {
        timeline.getKeyFrames().clear();
        timeline.getKeyFrames().add(new KeyFrame(Duration.millis(100),
                event -> w.moveChicken(move)));

        e.consume();
        timeline.setCycleCount(5);
        timeline.play();
        timeline.setOnFinished(event -> working = false);
    }
    

    // @FXML
    // private void onPause(ActionEvent e) {
    //     if (pauseAction) {
    //         timelinecars.pause(); // Pause the car movement timeline
    //         pauseAction = false;
    //     } else {
    //         timelinecars.play(); // Resume the car movement timeline
    //         pauseAction = true;
    //     }

    //     // Ensure the pane retains focus for key events
    //     gamePane.requestFocus();
    // }

    @FXML
    private void onPause(ActionEvent e) {
        if (pauseAction) {
            timelinecars.pause();
            timeline.pause();
            TitleScreen.getMediaPlayer().pause(); // Pause music
            // pauseButton.setText("Resume"); // Optional: Change button text
            pauseAction = false;
        } else {
            timelinecars.play();
            timeline.play();
            TitleScreen.getMediaPlayer().play(); // Resume music
            // pauseButton.setText("Pause"); // Optional: Change button text back
            pauseAction = true;
        }
        gamePane.requestFocus();
    }

    @FXML
    private void onSave(ActionEvent e) {
        World w = World.getInstance();
        w.save();
        
    }

    @FXML
    private void onLoad(ActionEvent e) {
        World w = World.getInstance();
        w.setView(this);
        w.load();
        gamePane.requestFocus();
        update();
    }
}
