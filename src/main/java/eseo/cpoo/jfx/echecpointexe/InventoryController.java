package eseo.cpoo.jfx.echecpointexe;

import eseo.cpoo.jfx.echecpointexe.BoardAction.TurnManager;
import eseo.cpoo.jfx.echecpointexe.helper.InventoryManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class InventoryController {

    @FXML
    private Rectangle selectedTemplateZone;

    @FXML
    private Rectangle selectedPiecesDesignZone;

    @FXML
    private Rectangle selectedAvatarZone;

    @FXML
    private GridPane playerOneGrid;

    @FXML
    private GridPane playerTwoGrid;

    @FXML
    private VBox confirmVbox;

    @FXML
    private Text confirmText;

    @FXML
    private Button yesButton;

    private InventoryManager inventoryManager;

    @FXML
    void initialize() {
        inventoryManager = new InventoryManager();
        inventoryManager.generateInventoryGrid(playerOneGrid, TurnManager.getPlayerOne(), this);
        inventoryManager.generateInventoryGrid(playerTwoGrid, TurnManager.getPlayerTwo(), this);
    }

    @FXML
    void onYesButtonClicked(ActionEvent event) {
        // TODO
        System.out.println("Yes");
    }

    public void showConfirmBox(String article) {
        confirmText.setText("Quel joueur souhaites acheter l'article : " + article + " ?");
        confirmVbox.setVisible(true);
    }

}
