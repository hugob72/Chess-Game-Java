package eseo.cpoo.jfx;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.*;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.awt.geom.Point2D;

public class ChessBoardController {

    @FXML
    private GridPane chessGrid;

    private Piece[][] board = new Piece[8][8];
    private Piece selectedPiece = null;
    private Button selectedButton = null;

    @FXML
    public void initialize() {
        placeAllPieces();
        addClickHandlers();
    }

    private void placeAllPieces() {
        try {
            placeBackRow(0, true);  // Pièces noires
            placePawns(1, true);

            placeBackRow(7, false); // Pièces blanches
            placePawns(6, false);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'initialisation de l'échiquier", e);
        }
    }

    private void placeBackRow(int row, boolean isBlack) {
        Piece[] pieces = new Piece[] {
                new Rook(), new Knight(), new Bishop(), new Queen(),
                new King(), new Bishop(), new Knight(), new Rook()
        };
        String[] types = new String[] {
                "rook", "knight", "bishop", "queen", "king", "bishop", "knight", "rook"
        };

        for (int col = 0; col < 8; col++) {
            Piece piece = pieces[col];
            piece.setType(types[col]);
            piece.setPosition(new Point2D.Float(col, row));
            String color = isBlack ? "black" : "white";
            piece.setRenderUrl("/eseo/cpoo/jfx/echecpointexe/images/Chess_" + types[col] + "_" + color + ".png");
            board[row][col] = piece;
            Button square = getButtonAt(col, row);
            setPieceOnSquare(piece, square);
        }
    }

    private void placePawns(int row, boolean isBlack) {
        for (int col = 0; col < 8; col++) {
            Pawn pawn = new Pawn();
            pawn.setType("pawn");
            pawn.setPosition(new Point2D.Float(col, row));
            String color = isBlack ? "black" : "white";
            pawn.setRenderUrl("/eseo/cpoo/jfx/echecpointexe/images/Chess_pawn_" + color + ".png");
            board[row][col] = pawn;
            Button square = getButtonAt(col, row);
            setPieceOnSquare(pawn, square);
        }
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

    private ImageView creatPiecesView(java.io.InputStream imageStream) {
        Image image = new Image(imageStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);
        return imageView;
    }

    private void setPieceOnSquare(Piece piece, Button button) {
        if (button != null && piece.getRenderUrl() != null) {
            java.io.InputStream imageStream = getClass().getResourceAsStream(piece.getRenderUrl());
            if (imageStream == null) {
                System.err.println("Image introuvable : " + piece.getRenderUrl());
                return;
            }
            button.setGraphic(creatPiecesView(imageStream));
        }
    }

    private void clearSquare(Button button) {
        if (button != null) button.setGraphic(null);
    }

    private void addClickHandlers() {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof Button button) {
                button.setOnAction(e -> {
                    Integer col = GridPane.getColumnIndex(button);
                    Integer row = GridPane.getRowIndex(button);
                    if (col == null) col = 0;
                    if (row == null) row = 0;

                    handleClick(col, row, button);
                });
            }
        }
    }

    private void handleClick(int col, int row, Button button) {
        Piece clickedPiece = board[row][col];

        if (selectedPiece == null) {
            if (clickedPiece != null) {
                selectedPiece = clickedPiece;
                selectedButton = button;
            }
        } else {
            Point2D.Float oldPos = selectedPiece.getPosition();
            int startX = (int) oldPos.x;
            int startY = (int) oldPos.y;

            if (clickedPiece == null && selectedPiece.isMoveValid(startX, startY, col, row)) {
                clearSquare(selectedButton);
                board[startY][startX] = null;

                selectedPiece.setPosition(new Point2D.Float(col, row));
                board[row][col] = selectedPiece;
                setPieceOnSquare(selectedPiece, button);
            }else {
                System.out.println("Déplacement invalide pour la pièce : " + selectedPiece.getType());
            }
            selectedPiece = null;
            selectedButton = null;
        }
    }
}
