package app;

import java.io.IOException;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitleScreen {
    private static MediaPlayer mediaPlayer; 

    @FXML
    private VBox vBox;
    @FXML
    private RadioButton cheatButton;

    @FXML
    void onButtonClicked(ActionEvent event) {
        try {
            String musicFile = getClass().getResource("/Sound/background.mp3").toString();
            Media sound = new Media(musicFile);
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); 
            mediaPlayer.setVolume(0.5); // 50% volume
            mediaPlayer.play();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainWindow.fxml"));
            Parent gameRoot = loader.load();
            MainWindow mainWindow = loader.getController();
            boolean cheat = cheatButton.isSelected();
            
            mainWindow.initialize(cheat);
            
            Stage stage = (Stage) vBox.getScene().getWindow();
            stage.setScene(new Scene(gameRoot));
            stage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    @FXML
    void onLeaderboardClicked(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Leaderboard.fxml"));
            Parent gameRoot = loader.load();
            
            
            Stage stage = new Stage();
            stage.setScene(new Scene(gameRoot));
            stage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}