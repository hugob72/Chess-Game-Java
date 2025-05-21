package eseo.cpoo.jfx.echecpointexe;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class PromotionController {

    @FXML private Button queenButton;
    @FXML private Button rookButton;
    @FXML private Button bishopButton;
    @FXML private Button knightButton;

    private String chosenPiece = null;
    private boolean isWhite;

    public void setColor(boolean isWhite) {
        this.isWhite = isWhite;
        String color = isWhite ? "white" : "black";
        queenButton.setGraphic(new ImageView("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_queen_" + color + ".png"));
        rookButton.setGraphic(new ImageView("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_rook_" + color + ".png"));
        bishopButton.setGraphic(new ImageView("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_bishop_" + color + ".png"));
        knightButton.setGraphic(new ImageView("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_knight_" + color + ".png"));
    }
    public String getChosenPiece() {
        return chosenPiece;
    }

    @FXML
    private void handlePromotion(ActionEvent event) {
        Button source = (Button) event.getSource();
        if (source == queenButton) chosenPiece = "queen";
        else if (source == rookButton) chosenPiece = "rook";
        else if (source == bishopButton) chosenPiece = "bishop";
        else if (source == knightButton) chosenPiece = "knight";

        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
}
