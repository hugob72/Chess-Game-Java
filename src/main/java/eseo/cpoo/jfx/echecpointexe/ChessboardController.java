package eseo.cpoo.jfx.echecpointexe;

import eseo.cpoo.jfx.echecpointexe.object.pieces.King;
import eseo.cpoo.jfx.echecpointexe.object.pieces.Pawn;
import eseo.cpoo.jfx.echecpointexe.object.pieces.Piece;
import eseo.cpoo.jfx.echecpointexe.object.pieces.Queen;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.awt.geom.Point2D;

public class ChessboardController {
    @FXML
    private GridPane chessGrid;

    @FXML
    public void initialize() {
        //#region placer le roi noir
        King king = new King();
        king.setPosition(new Point2D.Float(4, 0));
        king.setRenderUrl("/eseo/cpoo/jfx/demo/images/Chess_king_black.png");
        Button squareKing = getButtonAt(4, 0);
        setPieceOnSquare(king, squareKing);
        //#endregion

        //#region placer la reine noire
        Queen queen = new Queen();
        queen.setPosition(new Point2D.Float(3, 0)); // ✅ bonne case
        queen.setRenderUrl("/eseo/cpoo/jfx/demo/images/Chess_queen_black.png");
        Button squareQueen = getButtonAt(3, 0);
        setPieceOnSquare(queen, squareQueen);
        //#endregion

        //#region placer les pions noirs
        for (int col = 0; col < 8; col++) {
            Pawn pawn = new Pawn();
            pawn.setPosition(new Point2D.Float(col, 1));
            pawn.setRenderUrl("/eseo/cpoo/jfx/demo/images/Chess_pawn_black.png");
            Button squarePaw = getButtonAt(col, 1);
            setPieceOnSquare(pawn, squarePaw);
        }
        //#endregion
    }


    private Button getButtonAt(int col, int row) {
        for (Node node : chessGrid.getChildren()) {
            Integer columnIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);

            if (columnIndex == null) columnIndex = 0;
            if (rowIndex == null) rowIndex = 0;

            if (columnIndex == col && rowIndex == row && node instanceof Button) {
                return (Button) node;
            }
        }
        return null;
    }
    private ImageView creatPiecesView(java.io.InputStream imageStream ){
        Image image = new Image(imageStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);

        return imageView;
    };


    private void setPieceOnSquare(Piece piece, Button button) {

        //add pawn
        java.io.InputStream imageStream;
        if (button != null && piece.getRenderUrl() != null) {
            imageStream = getClass().getResourceAsStream(piece.getRenderUrl());

            if (imageStream == null) {
                System.err.println("Image introuvable : " + piece.getRenderUrl());
                return;
            }
            button.setGraphic(creatPiecesView(imageStream));
        }

    }
}