package eseo.cpoo.jfx.echecpointexe.BoardAction;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

/**
 * Gère les tours de jeu entre les deux joueurs.
 * Suit l'état du joueur actif et s'il est en échec.
 */
public class TurnManager {

    private static Player playerOne;
    private static Player playerTwo;
    private static Player currentPlayer;
    private boolean playerOneInCheck;
    private boolean playerTwoInCheck;
    private APiece[][] board = new APiece[8][8];
    private List<APiece> aPieceList = new ArrayList<>();
    private PieceDesign selectedPieceDesign;
    private Template selectedTemplate;

    public TurnManager() {
        selectedPieceDesign = new PieceDesign("Default", 700,"/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne");
        selectedTemplate = new Template("Template1", 1200,"#fdffcf","orange");
    }

    /**
     * Passe au tour du joueur suivant.
     */
    public void nextTurn() {
        currentPlayer = getNextPlayer();
    }

    /**
     * Retourne le joueur dont c'est actuellement le tour.
     *
     * @return Color.WHITE ou Color.BLACK
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public static Player getPlayerOne() {
        return playerOne;
    }

    public static void setPlayerOne(Player playerOne) {
        TurnManager.playerOne = playerOne;
    }

    public static Player getPlayerTwo() {
        return playerTwo;
    }

    public static void setPlayerTwo(Player playerTwo) {
        TurnManager.playerTwo = playerTwo;
    }

    public static void setCurrentPlayer(Player currentPlayer) {
        TurnManager.currentPlayer = currentPlayer;
    }

    public APiece[][] getBoard() {
        return board;
    }

    public void setBoard(APiece[][] board) {
        this.board = board;
    }

    public List<APiece> getAPieceList() {
        return aPieceList;
    }

    public void setAPieceList(List<APiece> aPieceList) {
        this.aPieceList = aPieceList;
    }

    public PieceDesign getSelectedPieceDesign() {
        return selectedPieceDesign;
    }

    public void setSelectedPieceDesign(PieceDesign selectedPieceDesign) {
        this.selectedPieceDesign = selectedPieceDesign;
    }

    public Template getSelectedTemplate() {
        return selectedTemplate;
    }

    public void setSelectedTemplate(Template selectedTemplate) {
        this.selectedTemplate = selectedTemplate;
    }

    /**
     * Retourne le joueur qui jouera après ce tour.
     *
     * @return Color opposée à currentPlayer
     */
    public Player getNextPlayer() {
        return currentPlayer.equals(playerOne) ? playerTwo : playerOne;
    }

    /**
     * Vérifie si le joueur actuellement actif est en échec.
     *
     * @return true si le joueur est en échec
     */
    public boolean isCurrentPlayerInCheck() {
        return isPlayerInCheck(currentPlayer);
    }

    /**
     * Définit l’état d’échec pour un joueur.
     *
     * @param playerColor Couleur du joueur
     * @param isInCheck true si ce joueur est en échec
     */
    public void setPlayerInCheck(Color playerColor, boolean isInCheck) {
        if (playerColor.equals(Color.WHITE)) {
            playerOneInCheck = isInCheck;
        } else if (playerColor.equals(Color.BLACK)) {
            playerTwoInCheck = isInCheck;
        }
    }

    /**
     * Vérifie si un joueur spécifique est en échec.
     *
     * @param player joueur concerné
     * @return true si ce joueur est en échec
     */
    public boolean isPlayerInCheck(Player player) {
        return player.equals(playerOne) ? playerOneInCheck : playerTwoInCheck;
    }

    /**
     * Réinitialise le manager à son état initial.
     */
    public void reset() {
        currentPlayer = playerOne;
        playerOneInCheck = false;
        playerTwoInCheck = false;
    }
}
