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

    /** Joueur 1. */
    private static Player playerOne;

    /** Joueur 2. */
    private static Player playerTwo;

    /** Joueur actuellement sélectionné dans un contexte donné. */
    private static Player currentPlayer;

    /** Plateau de jeu contenant toutes les pièces. */
    private APiece[][] board = new APiece[8][8];

    /** Liste des pièces en jeu. */
    private List<APiece> pieces = new ArrayList<>();

    /** Design de pièce actuellement sélectionné. */
    private PieceDesign selectedPieceDesign;

    /** Thème de plateau actuellement sélectionné. */
    private Template selectedTemplate;

    /** Couleur du joueur actif. */
    private Color currentPlayerColor;

    /** État d'échec du joueur blanc. */
    private boolean whiteInCheck;

    /** État d'échec du joueur noir. */
    private boolean blackInCheck;

    /**
     * Constructeur par défaut.
     * Initialise les paramètres de jeu à l’état initial.
     */
    public TurnManager() {
        this.currentPlayerColor = Color.WHITE;
        this.whiteInCheck = false;
        this.blackInCheck = false;
        this.selectedPieceDesign = new PieceDesign("Default", 700,
                "/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne");
        this.selectedTemplate = new Template("Template1", 1200, "#fdffcf", "orange");
    }

    /**
     * Passe au tour du joueur suivant.
     */
    public void nextTurn() {
        currentPlayerColor = getNextPlayer();
    }

    /**
     * Retourne le joueur actif.
     *
     * @return Color.WHITE ou Color.BLACK
     */
    public Color getCurrentPlayer() {
        return currentPlayerColor;
    }

    /**
     * Retourne le joueur 1.
     *
     * @return joueur un
     */
    public static Player getPlayerOne() {
        return playerOne;
    }

    /**
     * Définit le joueur 1.
     *
     * @param playerOne joueur un
     */
    public static void setPlayerOne(Player playerOne) {
        TurnManager.playerOne = playerOne;
    }

    /**
     * Retourne le joueur 2.
     *
     * @return joueur deux
     */
    public static Player getPlayerTwo() {
        return playerTwo;
    }

    /**
     * Définit le joueur 2.
     *
     * @param playerTwo joueur deux
     */
    public static void setPlayerTwo(Player playerTwo) {
        TurnManager.playerTwo = playerTwo;
    }

    /**
     * Définit le joueur actuellement sélectionné.
     *
     * @param currentPlayer joueur courant
     */
    public static void setCurrentPlayer(Player currentPlayer) {
        TurnManager.currentPlayer = currentPlayer;
    }

    /**
     * Retourne le plateau de jeu.
     *
     * @return tableau 2D de pièces
     */
    public APiece[][] getBoard() {
        return board;
    }

    /**
     * Met à jour le plateau.
     *
     * @param board tableau de pièces
     */
    public void setBoard(APiece[][] board) {
        this.board = board;
    }

    /**
     * Retourne la liste des pièces en jeu.
     *
     * @return liste de pièces
     */
    public List<APiece> getAPieceList() {
        return pieces;
    }

    /**
     * Définit la liste des pièces.
     *
     * @param pieces liste à assigner
     */
    public void setAPieceList(List<APiece> pieces) {
        this.pieces = pieces;
    }

    /**
     * Retourne le design de pièce sélectionné.
     *
     * @return design
     */
    public PieceDesign getSelectedPieceDesign() {
        return selectedPieceDesign;
    }

    /**
     * Définit le design de pièce sélectionné.
     *
     * @param selectedPieceDesign design à assigner
     */
    public void setSelectedPieceDesign(PieceDesign selectedPieceDesign) {
        this.selectedPieceDesign = selectedPieceDesign;
    }

    /**
     * Retourne le thème du plateau.
     *
     * @return thème de couleurs
     */
    public Template getSelectedTemplate() {
        return selectedTemplate;
    }

    /**
     * Définit le thème du plateau.
     *
     * @param selectedTemplate thème à assigner
     */
    public void setSelectedTemplate(Template selectedTemplate) {
        this.selectedTemplate = selectedTemplate;
    }

    /**
     * Retourne le joueur qui doit jouer après.
     *
     * @return couleur opposée à currentPlayerColor
     */
    public Color getNextPlayer() {
        return currentPlayerColor.equals(Color.WHITE) ? Color.BLACK : Color.WHITE;
    }

    /**
     * Indique si le joueur actuel est en échec.
     *
     * @return true si en échec
     */
    public boolean isCurrentPlayerInCheck() {
        return isPlayerInCheck(currentPlayerColor);
    }

    /**
     * Met à jour l'état d’échec d’un joueur.
     *
     * @param playerColor couleur du joueur
     * @param isInCheck vrai si en échec
     */
    public void setPlayerInCheck(Color playerColor, boolean isInCheck) {
        if (playerColor.equals(Color.WHITE)) {
            whiteInCheck = isInCheck;
        } else if (playerColor.equals(Color.BLACK)) {
            blackInCheck = isInCheck;
        }
    }

    /**
     * Vérifie si un joueur est en échec.
     *
     * @param playerColor couleur du joueur
     * @return true si en échec
     */
    public boolean isPlayerInCheck(Color playerColor) {
        return playerColor.equals(Color.WHITE) ? whiteInCheck : blackInCheck;
    }

    /**
     * Réinitialise l'état du jeu.
     */
    public void reset() {
        currentPlayerColor = Color.WHITE;
        whiteInCheck = false;
        blackInCheck = false;
    }
}
