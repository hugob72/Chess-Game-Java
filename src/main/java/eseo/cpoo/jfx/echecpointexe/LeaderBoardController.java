package eseo.cpoo.jfx.echecpointexe;

import com.google.gson.*;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.io.*;

public class LeaderBoardController {

    @FXML
    private VBox leaderboardVBox;

    @FXML
    private Button okButton;

    @FXML
    public void initialize() {
        try {
            // Lire le fichier players.json depuis les ressources
            InputStream inputStream = getClass().getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/datas/players.json");
            InputStreamReader reader = new InputStreamReader(inputStream);

            // Parser le JSON
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray playersArray = jsonObject.getAsJsonArray("players");

            for (JsonElement element : playersArray) {
                JsonObject playerObj = element.getAsJsonObject();

                // Création d'un HBox pour le joueur
                HBox playerBox = new HBox();
                playerBox.setSpacing(20);
                playerBox.setAlignment(Pos.CENTER_LEFT);
                playerBox.setStyle("-fx-padding: 10;");

                Text nameText = new Text(playerObj.get("nickname").getAsString());
                Text scoreText = new Text(Integer.toString(playerObj.get("elo").getAsInt()));

                nameText.setStyle("-fx-fill: white;");
                nameText.setWrappingWidth(500);
                HBox.setHgrow(nameText, Priority.ALWAYS);

                scoreText.setStyle("-fx-fill: white;");
                scoreText.setWrappingWidth(500);
                HBox.setHgrow(scoreText, Priority.ALWAYS);

                playerBox.getChildren().addAll(nameText, scoreText);
                leaderboardVBox.getChildren().add(playerBox);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void okButtonClicked(ActionEvent event) {
        ((javafx.stage.Stage) okButton.getScene().getWindow()).close();
    }

}
