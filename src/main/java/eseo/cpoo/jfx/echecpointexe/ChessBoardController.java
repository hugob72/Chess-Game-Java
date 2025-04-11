package eseo.cpoo.jfx.echecpointexe;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import eseo.cpoo.jfx.echecpointexe.BoardAction.TurnManager;
import eseo.cpoo.jfx.echecpointexe.BoardAction.KingDetector;
import eseo.cpoo.jfx.echecpointexe.object.APiece;
import eseo.cpoo.jfx.echecpointexe.util.ImageHelper;
import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;

public class ChessBoardController {

    @FXML private GridPane chessGrid;
    @FXML private TextArea logBox;
    @FXML private Label statusLabel;

    private final APiece[][] board = new APiece[8][8];
    private final TurnManager turnManager = new TurnManager();

    private APiece selectedAPiece;
    private Button selectedButton;

    @FXML
    public void initialize() {
        generateChessGrid();
        placeAllAPieces();
        addClickHandlers();
        updateStatus();
        log("0 Initialisation terminée");
    }

    private void updateStatus() {
        String colorName = turnManager.getCurrentPlayer().equals(Color.WHITE) ? "Blanc" : "Noir";
        statusLabel.setText("<=> Tour du joueur : " + colorName);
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

    private void placeAllAPieces() {
        placeBackRow(0, true);
        placePawns(1, true);
        placeBackRow(7, false);
        placePawns(6, false);
    }

    private void placeBackRow(int row, boolean isBlack) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        String[] types = {"Rook", "Knight", "Bishop", "Queen", "King", "Bishop", "Knight", "Rook"};

        for (int col = 0; col < 8; col++) {
            APiece piece = PieceFactory.create(types[col], color);
            piece.setPosition(new Point2D(col, row));
            board[row][col] = piece;
            setAPieceOnSquare(piece, getButtonAt(col, row));
        }
    }

    private void placePawns(int row, boolean isBlack) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        for (int col = 0; col < 8; col++) {
            APiece pawn = PieceFactory.create("Pawn", color);
            pawn.setPosition(new Point2D(col, row));
            board[row][col] = pawn;
            setAPieceOnSquare(pawn, getButtonAt(col, row));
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

    private void setAPieceOnSquare(APiece piece, Button button) {
        if (button != null && piece.getRenderUrl() != null) {
            try {
                button.setGraphic(ImageHelper.createImageView(piece.getRenderUrl()));
            } catch (IllegalArgumentException | NullPointerException e) {
                log("X Erreur image : " + e.getMessage());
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
        APiece clickedPiece = board[row][col];

        // Sélection d'une pièce
        if (selectedAPiece == null) {
            if (clickedPiece != null && clickedPiece.getColor().equals(turnManager.getCurrentPlayer())) {
                selectedAPiece = clickedPiece;
                selectedButton = button;
                selectedAPiece.findValidDestinations(board);
                selectedAPiece.getValidDestinations().forEach(p ->
                        log("✔️ " + selectedAPiece.getType() + " peut aller en : " + (int) p.getX() + ", " + (int) p.getY()));
            } else {
                log("! Ce n'est pas à cette couleur de jouer !");
            }
            return;
        }

        // Une pièce est sélectionnée, on tente de la déplacer
        selectedAPiece.findValidDestinations(board);
        boolean isValidMove = selectedAPiece.getValidDestinations().stream()
                .anyMatch(p -> (int) p.getX() == col && (int) p.getY() == row);
        // TEST SI ON EST EN ÉCHEC
        Color currentPlayer = turnManager.getCurrentPlayer();

        if (KingDetector.isCheck(board, currentPlayer)) {
            // Simulation du coup
            Point2D from = selectedAPiece.getPosition();
            APiece backup = board[row][col];

            board[(int) from.getY()][(int) from.getX()] = null;
            board[row][col] = selectedAPiece;
            selectedAPiece.setPosition(new Point2D(col, row));

            boolean stillInCheck = KingDetector.isCheck(board, currentPlayer);

            // rollback
            board[(int) from.getY()][(int) from.getX()] = selectedAPiece;
            board[row][col] = backup;
            selectedAPiece.setPosition(from);

            if (stillInCheck) {
                log("⛔ Ce coup ne résout pas l'échec !");
                selectedAPiece = null;
                selectedButton = null;
                return;
            }
        }

        if (isValidMove) {
            Point2D oldPos = selectedAPiece.getPosition();
            int startX = (int) oldPos.getX();
            int startY = (int) oldPos.getY();

            clearSquare(selectedButton);
            APiece target = board[row][col];

            if (target != null && !target.getColor().equals(selectedAPiece.getColor())) {
                APiece.tryCapture(board, startX, startY, col, row);
                log("Capture !");
            } else {
                board[startY][startX] = null;
                selectedAPiece.setPosition(new Point2D(col, row));
                board[row][col] = selectedAPiece;
                log("=> Déplacement effectué.");
            }

            setAPieceOnSquare(selectedAPiece, button);
            if (selectedAPiece.isPawn()) {
                selectedAPiece.markAsMoved();
            }

            // Vérifie l'état du roi adverse avant de passer au tour suivant
            Color nextPlayer = turnManager.getNextPlayer();

            if (KingDetector.isCheckMate(board, nextPlayer)) {
                log("💀 Échec et mat pour le joueur " + (nextPlayer.equals(Color.WHITE) ? "blanc" : "noir") + " !");
                disableBoard();
                return;
            } else if (KingDetector.isCheck(board, nextPlayer)) {
                log("⚠️ Le roi " + (nextPlayer.equals(Color.WHITE) ? "blanc" : "noir") + " est en échec !");
            }

            // Passe au joueur suivant
            turnManager.nextTurn();
            updateStatus();
        } else {
            log("! Mouvement non autorisé !");
        }

        selectedAPiece = null;
        selectedButton = null;
    }



    private void disableBoard() {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof Button button) {
                button.setDisable(true);
            }
        }
    }

    private void log(String message) {
        if (logBox != null) {
            logBox.appendText(message + "\n");
        } else {
            System.out.println("LOG: " + message);
        }
    }
}
