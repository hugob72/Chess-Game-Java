package eseo.cpoo.jfx.echecpointexe;

import eseo.cpoo.jfx.echecpointexe.BoardAction.TurnManager;
import eseo.cpoo.jfx.echecpointexe.helper.InventoryManager;
import eseo.cpoo.jfx.echecpointexe.helper.ShopManager;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.article.Avatar;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.utils.ImageHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class InventoryController {

    @FXML
    private HBox selectedTemplateHBox;

    @FXML
    private HBox selectedPiecesDesignHBox;

    @FXML
    private HBox selectedAvatarHBox;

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
        try {
            Article preSelectedArticle = inventoryManager.getPreSelectedArticle();
            if (preSelectedArticle instanceof PieceDesign) {
                PieceDesign pieceDesign = (PieceDesign) preSelectedArticle;
                selectedPiecesDesignHBox.getChildren().clear();
                selectedPiecesDesignHBox.getChildren().add(ImageHelper.createImageView(pieceDesign.getPathRessource()));
            } else if (preSelectedArticle instanceof Avatar) {
                Avatar avatar = (Avatar) preSelectedArticle;
                selectedAvatarHBox.getChildren().clear();
                selectedAvatarHBox.getChildren().add(ImageHelper.createImageView(avatar.getPathRessource()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void onBackButtonClicked(ActionEvent event) {
        try {
            //Navigation
            // TODO : A corriger, cela risque de réinitialiser le plateau
            Parent inventoryView = FXMLLoader.load(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/chessboard-view.fxml"));
            Scene chessboardScene = new Scene(inventoryView);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(chessboardScene);
            stage.setTitle("EchecpointExe - Plateau");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showConfirmBox(String article) {
        confirmText.setText("Souhaitez-vous équiper cet article : " + article + " ?");
        confirmVbox.setVisible(true);
    }

}
