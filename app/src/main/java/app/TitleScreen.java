package app;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitleScreen {
    
    @FXML
    private VBox vBox;

    @FXML
    void onButtonClicked(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("TitleScreen.fxml"));
            VBox titleScreenBoard = loader.load();

            Stage stage = (Stage) vBox.getScene().getWindow();
            stage.setScene(new Scene(titleScreenBoard));
            stage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
