package app;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitleScreen {

    @FXML
    private VBox vBox;



    @FXML
    void onButtonClicked(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainWindow.fxml"));
            Parent gameRoot = loader.load();
            
            Stage stage = (Stage) vBox.getScene().getWindow();
            stage.setScene(new Scene(gameRoot));
            stage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
