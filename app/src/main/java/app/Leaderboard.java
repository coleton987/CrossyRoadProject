package app;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Leaderboard {
    @FXML
    private Label first;
    @FXML
    private Label second;
    @FXML
    private Label third;
    @FXML
    private Label fourth;
    @FXML
    private Label fifth;
    @FXML
    private VBox vBox;

    public void initialize() {
        
        try (var reader = new DataInputStream(new FileInputStream("Leaderboard.dat"))) {

            first.setText("1 :" +Integer.toString(reader.readInt()));
            second.setText("2 :" +Integer.toString(reader.readInt()));
            third.setText("3 :" +Integer.toString(reader.readInt()));
            fourth.setText("4 :" +Integer.toString(reader.readInt()));
            fifth.setText("5 :" +Integer.toString(reader.readInt()));
        } catch (FileNotFoundException e) {
            System.out.println("There was no data file found.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void onClose(ActionEvent e){
        Stage stage = (Stage) vBox.getScene().getWindow();
        stage.close();
    }
}
