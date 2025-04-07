package eseo.cpoo.jfx;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.*;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.actions.CapturePieces;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.awt.geom.Point2D;

public class ChessBoardController {

    @FXML
    private GridPane chessGrid;

    private final Piece[][] board = new Piece[8][8];
    private Piece selectedPiece = null;
    private Button selectedButton = null;

    @FXML
    public void initialize() {
        placeAllPieces();
        addClickHandlers();
    }

    // Placement initial des pièces
    private void placeAllPieces() {
        try {
            placeBackRow(0, true);   // Noirs
            placePawns(1, true);
            placeBackRow(7, false);  // Blancs
            placePawns(6, false);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'initialisation de l'échiquier", e);
        }
    }

    private void placeBackRow(int row, boolean isBlack) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        Piece[] pieces = {
                new Rook(color), new Knight(color), new Bishop(color), new Queen(color),
                new King(color), new Bishop(color), new Knight(color), new Rook(color)
        };

        for (int col = 0; col < 8; col++) {
            Piece piece = pieces[col];

            Point2D.Float position = new Point2D.Float(col, row);

            piece.setColor(color);
            piece.setPosition(position);

            board[row][col] = piece;
            setPieceOnSquare(piece, getButtonAt(col, row));
        }
    }

    private void placePawns(int row, boolean isBlack) {
        for (int col = 0; col < 8; col++) {
            Color color = isBlack ? Color.BLACK : Color.WHITE;
            Pawn pawn = new Pawn(color);
            Point2D.Float position = new Point2D.Float(col, row);
            pawn.setPosition(position);

            board[row][col] = pawn;
            setPieceOnSquare(pawn, getButtonAt(col, row));
        }
    }

    // Récupère le bouton correspondant à une case (col, row)
    private Button getButtonAt(int col, int row) {
        for (Node node : chessGrid.getChildren()) {
            Integer c = GridPane.getColumnIndex(node);
            Integer r = GridPane.getRowIndex(node);
            if (c == null) c = 0;
            if (r == null) r = 0;

            if (c == col && r == row && node instanceof Button btn) {
                return btn;
            }
        }
        return null;
    }

    private void setPieceOnSquare(Piece piece, Button button) {
        if (button != null && piece.getRenderUrl() != null) {
            try (var imageStream = getClass().getResourceAsStream(piece.getRenderUrl())) {
                if (imageStream == null) {
                    System.err.println("Image introuvable : " + piece.getRenderUrl());
                    return;
                }
                ImageView view = createPieceView(imageStream);
                button.setGraphic(view);
            } catch (Exception e) {
                System.err.println("Erreur de chargement image : " + e.getMessage());
            }
        }
    }

    private ImageView createPieceView(java.io.InputStream imageStream) {
        Image image = new Image(imageStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);
        return imageView;
    }

    private void clearSquare(Button button) {
        if (button != null) {
            button.setGraphic(null);
        }
    }

    // Ajoute les gestionnaires de clic sur toutes les cases
    private void addClickHandlers() {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof Button button) {
                button.setOnAction(event -> {
                    int col = GridPane.getColumnIndex(button) != null ? GridPane.getColumnIndex(button) : 0;
                    int row = GridPane.getRowIndex(button) != null ? GridPane.getRowIndex(button) : 0;
                    handleClick(col, row, button);
                });
            }
        }
    }

    // Gère le clic sur une case
    private void handleClick(int col, int row, Button button) {
        Piece clickedPiece = board[row][col];

        if (selectedPiece == null) {
            if (clickedPiece != null) {
                selectedPiece = clickedPiece;
                selectedButton = button;

                selectedPiece.findValidDestinations(board);
                for (var move : selectedPiece.getValidDestinations()) {
                    System.out.println("Peut se déplacer en : " + move.x + "," + move.y);
                }
            }
        } else {
            selectedPiece.findValidDestinations(board);
            boolean isValid = selectedPiece.getValidDestinations().stream()
                    .anyMatch(p -> p.x == col && p.y == row);

            if (isValid) {
                Point2D.Float oldPos = selectedPiece.getPosition();
                int startX = (int) oldPos.x;
                int startY = (int) oldPos.y;

                clearSquare(selectedButton);

                Piece target = board[row][col];

                if (target != null && !target.getColor().equals(selectedPiece.getColor())) {
                    CapturePieces.tryCapture(board, startX, startY, col, row);
                } else {
                    board[startY][startX] = null;
                    selectedPiece.setPosition(new Point2D.Float(col, row));
                    board[row][col] = selectedPiece;
                }

                setPieceOnSquare(selectedPiece, button);

                if (selectedPiece instanceof Pawn pawn) {
                    pawn.setFirstMove(false);
                }
            } else {
                System.out.println("⛔ Déplacement non autorisé !");
            }

            selectedPiece = null;
            selectedButton = null;
        }
    }


}
