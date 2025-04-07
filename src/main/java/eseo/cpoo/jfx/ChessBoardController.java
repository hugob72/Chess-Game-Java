package eseo.cpoo.jfx;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import eseo.cpoo.jfx.BoardAction.TurnManager;
import eseo.cpoo.jfx.echecpointexe.object.Piece;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.*;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.actions.CapturePieces;

public class ChessBoardController {

    @FXML private GridPane chessGrid;
    @FXML private TextArea logBox;
    @FXML private Label statusLabel;

    private final Piece[][] board = new Piece[8][8];
    private final TurnManager turnManager = new TurnManager();

    private Piece selectedPiece;
    private Button selectedButton;

    @FXML
    public void initialize() {
        generateChessGrid();
        placeAllPieces();
        addClickHandlers();
        updateStatus();
        log("✅ Initialisation terminée");
    }

    private void updateStatus() {
        String colorName = turnManager.getCurrentPlayer().equals(Color.WHITE) ? "Blanc" : "Noir";
        statusLabel.setText("🔁 Tour du joueur : " + colorName);
    }

    private void generateChessGrid() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Button square = new Button();
                square.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                square.getStyleClass().add((row + col) % 2 == 0 ? "yellow" : "orange");
                chessGrid.add(square, col, row);
            }
        }
    }

    private void placeAllPieces() {
        try {
            placeBackRow(0, true);
            placePawns(1, true);
            placeBackRow(7, false);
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
            piece.setPosition(new Point2D(col, row));
            board[row][col] = piece;
            setPieceOnSquare(piece, getButtonAt(col, row));
        }
    }

    private void placePawns(int row, boolean isBlack) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        for (int col = 0; col < 8; col++) {
            Pawn pawn = new Pawn(color);
            pawn.setPosition(new Point2D(col, row));
            board[row][col] = pawn;
            setPieceOnSquare(pawn, getButtonAt(col, row));
        }
    }

    private Button getButtonAt(int col, int row) {
        for (Node node : chessGrid.getChildren()) {
            Integer c = GridPane.getColumnIndex(node);
            Integer r = GridPane.getRowIndex(node);
            if ((c == null ? 0 : c) == col && (r == null ? 0 : r) == row && node instanceof Button btn) {
                return btn;
            }
        }
        return null;
    }

    private void setPieceOnSquare(Piece piece, Button button) {
        if (button != null && piece.getRenderUrl() != null) {
            try (var stream = getClass().getResourceAsStream(piece.getRenderUrl())) {
                if (stream == null) {
                    log("⚠️ Image introuvable : " + piece.getRenderUrl());
                    return;
                }
                Image image = new Image(stream);
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(30);
                imageView.setFitHeight(30);
                button.setGraphic(imageView);
            } catch (Exception e) {
                log("❌ Erreur image : " + e.getMessage());
            }
        }
    }

    private void clearSquare(Button button) {
        if (button != null) {
            button.setGraphic(null);
        }
    }

    private void addClickHandlers() {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof Button button) {
                button.setOnAction(e -> {
                    int col = GridPane.getColumnIndex(button) != null ? GridPane.getColumnIndex(button) : 0;
                    int row = GridPane.getRowIndex(button) != null ? GridPane.getRowIndex(button) : 0;
                    handleClick(col, row, button);
                });
            }
        }
    }

    private void handleClick(int col, int row, Button button) {
        Piece clickedPiece = board[row][col];

        if (selectedPiece == null) {
            if (clickedPiece != null && clickedPiece.getColor().equals(turnManager.getCurrentPlayer())) {
                selectedPiece = clickedPiece;
                selectedButton = button;
                selectedPiece.findValidDestinations(board);
                selectedPiece.getValidDestinations().forEach(p ->
                        log("✔️ " + selectedPiece.getType() + " peut aller en : " + (int)p.getX() + ", " + (int)p.getY()));
            } else {
                log("⛔ Ce n'est pas à cette couleur de jouer !");
            }
            return;
        }

        // Si une pièce est déjà sélectionnée
        selectedPiece.findValidDestinations(board);
        boolean isValidMove = selectedPiece.getValidDestinations().stream()
                .anyMatch(p -> (int)p.getX() == col && (int)p.getY() == row);

        if (isValidMove) {
            Point2D oldPos = selectedPiece.getPosition();
            int startX = (int) oldPos.getX();
            int startY = (int) oldPos.getY();

            clearSquare(selectedButton);
            Piece target = board[row][col];

            if (target != null && !target.getColor().equals(selectedPiece.getColor())) {
                CapturePieces.tryCapture(board, startX, startY, col, row);
                log("🎯 Capture !");
            } else {
                board[startY][startX] = null;
                selectedPiece.setPosition(new Point2D(col, row));
                board[row][col] = selectedPiece;
                log("➡️ Déplacement effectué.");
            }

            setPieceOnSquare(selectedPiece, button);
            if (selectedPiece instanceof Pawn pawn) {
                pawn.setFirstMove(false);
            }

            turnManager.nextTurn();
            updateStatus();
        } else {
            log("⛔ Mouvement non autorisé !");
        }

        selectedPiece = null;
        selectedButton = null;
    }

    private void log(String message) {
        if (logBox != null) {
            logBox.appendText(message + "\n");
        } else {
            System.out.println("LOG: " + message); // fallback console
        }
    }
}
