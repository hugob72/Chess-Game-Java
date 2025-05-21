package eseo.cpoo.jfx.echecpointexe;

import eseo.cpoo.jfx.echecpointexe.BoardAction.GameManager;
import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;
import eseo.cpoo.jfx.echecpointexe.helper.InventoryManager;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.article.Avatar;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.utils.ImageHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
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

    //TODO nécessaire ?
    @FXML
    private Button yesButton;

    private GameManager gameManager;

    private InventoryManager inventoryManager;

    @FXML
    void initialize() {
        gameManager = new GameManager();
        inventoryManager = new InventoryManager();
    }

    @FXML
    void onYesButtonClicked(ActionEvent event) {
        try {
            Article preSelectedArticle = inventoryManager.getPreSelectedArticle();
            if (preSelectedArticle instanceof PieceDesign) {
                PieceDesign pieceDesign = (PieceDesign) preSelectedArticle;
                selectedPiecesDesignHBox.getChildren().clear();
                selectedPiecesDesignHBox.getChildren().add(ImageHelper.createImageView(pieceDesign.getPathResource() + "/Chess_rook_white.png"));
                PieceFactory.changePiecesRenderUrl(gameManager.getBoard(), pieceDesign.getPathResource() + "/Chess_");
                gameManager.setSelectedPieceDesign(pieceDesign);
            } else if (preSelectedArticle instanceof Avatar) {
                Avatar avatar = (Avatar) preSelectedArticle;
                selectedAvatarHBox.getChildren().clear();
                selectedAvatarHBox.getChildren().add(ImageHelper.createImageView(avatar.getPathResource()));
            } else if (preSelectedArticle instanceof Template) {
                Template template = (Template) preSelectedArticle;
                selectedTemplateHBox.getChildren().clear();
                selectedTemplateHBox.getChildren().add(createTemplateColorHBox(template));
                gameManager.setSelectedTemplate(template);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void onBackButtonClicked(ActionEvent event) {
        try {
            //Navigation
            FXMLLoader inventoryView = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/chessboard-view.fxml"));
            Parent chessboard = inventoryView.load();
            ChessBoardController controller = inventoryView.getController();
            controller.getStartedGame(gameManager);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(chessboard));
            stage.setTitle("EchecpointExe - Plateau");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //TODO Private ?
    public HBox createTemplateColorHBox(Template template) {
        Region leftColor = new Region();
        leftColor.setPrefSize(100, 20);
        leftColor.setStyle("-fx-background-color: " + template.getFirstColor());

        Region rightColor = new Region();
        rightColor.setPrefSize(100, 20);
        rightColor.setStyle("-fx-background-color: " + template.getSecondColor());

        HBox colorBox = new HBox(leftColor, rightColor);
        colorBox.setSpacing(2);
        colorBox.setAlignment(Pos.CENTER);
        return colorBox;
    }

    public void generateInventoryGrids() {
        inventoryManager.generateInventoryGrid(playerOneGrid, gameManager.getPlayerOne(), this);
        inventoryManager.generateInventoryGrid(playerTwoGrid, gameManager.getPlayerTwo(), this);
    }

    public void showConfirmBox(String article) {
        confirmText.setText("Souhaitez-vous équiper cet article : " + article + " ?");
        confirmVbox.setVisible(true);
    }

    public void setGameManager(GameManager gameManager) {
        this.gameManager = gameManager;
        generateInventoryGrids();
        getSelectedDesign();
    }

    public void getSelectedDesign() {
        selectedTemplateHBox.getChildren().clear();
        selectedPiecesDesignHBox.getChildren().add(ImageHelper.createImageView(gameManager.getSelectedPieceDesign().getPathResource() + "/Chess_rook_white.png"));
        selectedTemplateHBox.getChildren().add(createTemplateColorHBox(gameManager.getSelectedTemplate()));
    }

}
