package eseo.cpoo.jfx.echecpointexe;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.pieces.Pawn;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import eseo.cpoo.jfx.echecpointexe.BoardAction.GameManager;
import eseo.cpoo.jfx.echecpointexe.utils.ImageHelper;
import eseo.cpoo.jfx.echecpointexe.helper.BoardInitializer;
import eseo.cpoo.jfx.echecpointexe.helper.GridManager;
import javafx.scene.shape.Circle;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Contrôleur principal pour la gestion de l'échiquier dans l'application JavaFX.
 * Gère l'initialisation du plateau, les interactions utilisateur, le placement et
 * les déplacements des pièces, ainsi que la détection des situations de jeu comme
 * l'échec et l'échec et mat.
 */
public class ChessBoardController {

    @FXML
    private GridPane chessGrid; // Grille représentant le plateau d'échecs
    @FXML
    private TextArea logBox;    // Zone d'affichage des logs
    @FXML
    private Label statusLabel;  // Indicateur du joueur actif
    @FXML
    private Button shopButton;
    @FXML
    private Button inventoryButton;
    @FXML
    private Button rankButton;
    @FXML
    private Button exitButton;

    private GameManager gameManager;

    /** Pièce sélectionnée */
    private APiece selectedAPiece;

    /** Bouton de l'échiquier sélectionné (correspond à une case) */
    private Button selectedButton;

    /** Dernier bouton sélectionné */
    private Button lastSelectedButton;

    /** Liste des cercles visibles indiquant les destinations possibles */
    private List<Circle> possibilities = new ArrayList<>();

    private Stage leaderBoardModal;

    /**
     * Initialisation de la grille par les helper (compartimentation des méthodes et object à générer)
     * Affiche un log de fin d'initialisation
     */
    @FXML
    public void initialize() {
        // Génération de la partie, du plateau et placement des pièces (code souvent écrasé lorsque la vue est appelé par un autre controlleur)
        gameManager = new GameManager();
        GridManager.generateChessGrid(chessGrid, gameManager.getSelectedTemplate().getFirstColor(), gameManager.getSelectedTemplate().getSecondColor());
        BoardInitializer.placeAllPiecesInitialisation(gameManager.getBoard(), chessGrid, this::setAPieceOnSquare, gameManager.getPlayerOne(), gameManager.getPlayerTwo());

        addClickHandlers();
        updateStatus();

        // Ajout des images sur les boutons de l'IHM
        ImageHelper.setImageToButton(new Image(getClass().getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/images/icon/shop.png")), shopButton);
        ImageHelper.setImageToButton(new Image(getClass().getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/images/icon/rules.png")), inventoryButton);
        ImageHelper.setImageToButton(new Image(getClass().getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/images/icon/trophy.png")), rankButton);
        ImageHelper.setImageToButton(new Image(getClass().getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/images/icon/exit.png")), exitButton);

        log("Initialisation terminée");
    }

    @FXML
    public void onShopButtonClicked(ActionEvent event) {
        try {
            //Navigation
            FXMLLoader shopView = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/shop-view.fxml"));
            Parent shop = shopView.load();
            ShopController controller = shopView.getController();
            controller.setTurnManager(gameManager);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(shop));
            stage.setTitle("EchecpointExe - Boutique");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onInventoryButtonClicked(ActionEvent event) {
        try {
            //Navigation
            FXMLLoader inventoryView = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/inventory-view.fxml"));
            Parent inventory = inventoryView.load();
            InventoryController controller = inventoryView.getController();
            controller.setGameManager(gameManager);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(inventory));
            stage.setTitle("EchecpointExe - Inventaire");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onExitButtonClicked(ActionEvent event) {
        try {
            //Navigation
            FXMLLoader playerView = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/player-view.fxml"));
            Parent main = playerView.load();
            MainController controller = playerView.getController();
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(main));
            stage.setTitle("EchecpointExe - Inventaire");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onRankButtonClicked(ActionEvent event) throws IOException {
        final Stage dialog = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/leaderboard-view.fxml"));
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(leaderBoardModal);
        dialog.setTitle("Ajouter un étudiant");
        Scene dialogScene = new Scene(fxmlLoader.load(), 600, 550);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void updateStatus() {
        statusLabel.setText("<=\u003e Tour du joueur : " + gameManager.getCurrentPlayer().getNickname());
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
            if (node instanceof StackPane stackPane) {
                for (Node child : stackPane.getChildren()) {
                    if (child instanceof Button button) {
                        button.setOnAction(e -> {
                            int col = GridPane.getColumnIndex(stackPane) != null ? GridPane.getColumnIndex(stackPane) : 0;
                            int row = GridPane.getRowIndex(stackPane) != null ? GridPane.getRowIndex(stackPane) : 0;
                            handleClick(col, row, button);
                        });
                    }
                }
            }

        }
    }

    /**
     * Gère un clic utilisateur sur l'échiquier.
     * @param col colonne cliquée
     * @param row ligne cliquée
     * @param button bouton cliqué
     */
    void handleClick(int col, int row, Button button) {
        // Suppression du CSS d'une case cliquée pour le dernier bouton sélectionné
        if (lastSelectedButton != null && lastSelectedButton.getStyleClass().contains("dark-orange-clicked")) {
            lastSelectedButton.getStyleClass().remove("dark-orange-clicked");
        }

        // Suppression des destinations possibles pour la dernière pièces sélectionnée
        for (Circle circle: possibilities) {
            circle.setVisible(false);
        }
        possibilities.clear();

        // Gestion de l'action a effectué
        if (selectedAPiece == null) {
            handleSelection(col, row, button);
        } else {
            handleMove(col, row, button);
        }
    }

    /**
     * Traite la sélection d'une pièce sur la case donnée.
     * @param col colonne sélectionnée
     * @param row ligne sélectionnée
     * @param button bouton de la case
     */
    private void handleSelection(int col, int row, Button button) {
        APiece clickedPiece = gameManager.getBoard()[row][col];
        if (clickedPiece != null && gameManager.getCurrentPlayer().getPieces().contains(clickedPiece)) {
            selectedAPiece = clickedPiece;
            selectedButton = button;
            lastSelectedButton = button;
            selectedButton.getStyleClass().add("dark-orange-clicked");
            selectedAPiece.findValidDestinations(gameManager.getBoard());
            selectedAPiece.getValidDestinations().forEach(p -> {
                log("✔️ " + selectedAPiece.getType() + " peut aller en : " + (int) p.getX() + ", " + (int) p.getY());
                Circle destination = GridManager.getCircleAt(chessGrid, (int) p.getX(), (int) p.getY());
                possibilities.add(destination);
                destination.setVisible(true);
            });
        } else {
            log("! Ce n'est pas à cette couleur de jouer !");
        }
    }

    private void handleMove(int col, int row, Button button) {
        selectedAPiece.findValidDestinations(gameManager.getBoard());
        boolean isValidMove = selectedAPiece.getValidDestinations().stream()
                .anyMatch(p -> (int) p.getX() == col && (int) p.getY() == row);

        if (isInCheckAfterMove(col, row, this.gameManager.getCurrentPlayer())) {
            log("⛔ Ce coup ne résout pas l'échec !");
            clearSelection();
            return;
        }

        if (isValidMove) {
            performMove(col, row, button);
        } else {
            log("! Mouvement non autorisé !");
        }

        clearSelection();
    }

    private boolean isInCheckAfterMove(int col, int row, Player player) {
        if (!player.findKing().isCheck(gameManager.getBoard())) {return false;}

        Point2D from = selectedAPiece.getPosition();
        APiece backup = gameManager.getBoard()[row][col];

        gameManager.getBoard()[(int) from.getY()][(int) from.getX()] = null;
        gameManager.getBoard()[row][col] = selectedAPiece;
        selectedAPiece.setPosition(new Point2D(col, row));

        boolean stillInCheck = player.findKing().isCheck(gameManager.getBoard());

        gameManager.getBoard()[(int) from.getY()][(int) from.getX()] = selectedAPiece;
        gameManager.getBoard()[row][col] = backup;
        selectedAPiece.setPosition(from);

        return stillInCheck;
    }

    private void performMove(int col, int row, Button button) {
        Point2D oldPos = selectedAPiece.getPosition();
        int startX = (int) oldPos.getX();
        int startY = (int) oldPos.getY();

        clearSquare(selectedButton);
        APiece target = gameManager.getBoard()[row][col];

        if (target != null && !target.getColor().equals(selectedAPiece.getColor())) {
            APiece.tryCapture(gameManager.getBoard(), startX, startY, col, row);
            log("Capture !");
        } else {
            gameManager.getBoard()[startY][startX] = null;
            selectedAPiece.setPosition(new Point2D(col, row));
            gameManager.getBoard()[row][col] = selectedAPiece;
            log("=> Déplacement effectué.");
        }

        setAPieceOnSquare(selectedAPiece, button);
        if (selectedAPiece.isPawn()) {
            Pawn pawn = (Pawn) selectedAPiece;
            pawn.markAsMoved();
            int destRow = (int) selectedAPiece.getY();
            boolean isWhite = selectedAPiece.getColor().equals(Color.WHITE);

            if ((isWhite && destRow == 0) || (!isWhite && destRow == 7)) {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/promotion-view.fxml"));
                    Parent root = loader.load();

                    PromotionController controller = loader.getController();
                    controller.setColor(isWhite);

                    Stage stage = new Stage();
                    stage.setTitle("Promotion du pion");
                    stage.setScene(new Scene(root));
                    stage.showAndWait();

                    String choice = controller.getChosenPiece();
                    APiece newPiece = switch (choice) {
                        case "queen" -> new eseo.cpoo.jfx.echecpointexe.model.pieces.Queen(selectedAPiece.getColor());
                        case "rook" -> new eseo.cpoo.jfx.echecpointexe.model.pieces.Rook(selectedAPiece.getColor());
                        case "bishop" -> new eseo.cpoo.jfx.echecpointexe.model.pieces.Bishop(selectedAPiece.getColor());
                        case "knight" -> new eseo.cpoo.jfx.echecpointexe.model.pieces.Knight(selectedAPiece.getColor());
                        default -> selectedAPiece; // fallback
                    };
                    newPiece.setPosition(selectedAPiece.getPosition());
                    gameManager.getBoard()[(int) newPiece.getY()][(int) newPiece.getX()] = newPiece;
                    setAPieceOnSquare(newPiece, button);

                } catch (Exception e) {
                    log("Erreur lors de la promotion : " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        handlePostMove();
    }

    private void handlePostMove() {
        Player nextPlayer = gameManager.getNextPlayer();

        if (nextPlayer.findKing().isCheckMate(gameManager.getBoard())) {
            log("💀 Échec et mat pour le joueur " + (nextPlayer.equals(Color.WHITE) ? "blanc" : "noir") + " !");
            disableBoard();
        } else if (nextPlayer.findKing().isCheck(gameManager.getBoard())) {
            log("⚠️ Le roi " + (nextPlayer.equals(Color.WHITE) ? "blanc" : "noir") + " est en échec !");
        }

        gameManager.nextTurn();
        updateStatus();
    }

    private void clearSelection() {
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

    /** Récupère la partie renvoyée par un autre controlleur de l'application */
    public void getStartedGame(GameManager gameManager) {
        this.gameManager = gameManager;
        chessGrid.getChildren().clear();
        if (gameManager.getPlayerOne().getPieces().isEmpty() && gameManager.getPlayerTwo().getPieces().isEmpty()) {
            gameManager.initialise();
            GridManager.generateChessGrid(chessGrid, gameManager.getSelectedTemplate().getFirstColor(), gameManager.getSelectedTemplate().getSecondColor());
            BoardInitializer.placeAllPiecesInitialisation(gameManager.getBoard(), chessGrid, this::setAPieceOnSquare, gameManager.getPlayerOne(), gameManager.getPlayerTwo());
        } else {
            GridManager.generateChessGrid(chessGrid, gameManager.getSelectedTemplate().getFirstColor(), gameManager.getSelectedTemplate().getSecondColor());
            BoardInitializer.placeAllPieces(gameManager.getBoard(), chessGrid, this::setAPieceOnSquare);
        }
        updateStatus();
        addClickHandlers();
    }

    private void log(String message) {
        if (logBox != null) {
            logBox.appendText(message + "\n");
        } else {
            System.out.println("LOG: " + message);
        }
    }

}