package eseo.cpoo.jfx.echecpointexe.BoardAction;

import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;
import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.scene.paint.Color;

/**
 * Gère les tours de jeu entre les deux joueurs.
 * Suit l'état du joueur actif et s'il est en échec.
 */
public class GameManager {

    /** Joueur 1 (en blanc) */
    private Player playerOne;

    /** Joueur 2 (en noir) */
    private Player playerTwo;

    /** Joueur à qui c'est le tour */
    private Player currentPlayer;

    /** Échiquier */
    private APiece[][] board = new APiece[8][8];

    /** Design de la pièce sélectionné */
    private PieceDesign selectedPieceDesign;

    /** Template sélectionné pour la plateau */
    private Template selectedTemplate;


    public GameManager() {
        this.playerOne = new Player("Default player one");
        this.playerTwo = new Player("Default player two");
        this.currentPlayer = this.playerOne;
        selectedPieceDesign = new PieceDesign("Default", 700,"/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne");
        selectedTemplate = new Template("Template1", 1200,"#fdffcf","orange");
    }

    public GameManager(Player playerOne, Player playerTwo) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.currentPlayer = playerOne;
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
        return this.currentPlayer;
    }

    public Player getPlayerOne() {
        return this.playerOne;
    }

    public void setPlayerOne(Player playerOne) {
        this.playerOne = playerOne;
    }

    public Player getPlayerTwo() {
        return playerTwo;
    }

    public void setPlayerTwo(Player playerTwo) {
        this.playerTwo = playerTwo;
    }


    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public APiece[][] getBoard() {
        return this.board;
    }

    public void setBoard(APiece[][] board) {
        this.board = board;
    }

    public PieceDesign getSelectedPieceDesign() {
        return this.selectedPieceDesign;
    }

    public void setSelectedPieceDesign(PieceDesign selectedPieceDesign) {
        this.selectedPieceDesign = selectedPieceDesign;
    }

    public Template getSelectedTemplate() {
        return this.selectedTemplate;
    }

    public void setSelectedTemplate(Template selectedTemplate) {
        this.selectedTemplate = selectedTemplate;
    }

    public void initialise() {
        String[] types = {"Rook", "Knight", "Bishop", "Queen", "King", "Bishop", "Knight", "Rook"};

        // Création des pions
        for (int i = 0; i < 8; i++) {
            APiece piecePlayerOne =  PieceFactory.create("Pawn", Color.WHITE, i, 6);
            APiece piecePlayerTwo =  PieceFactory.create("Pawn", Color.BLACK, i, 1);
            this.playerOne.addPieces(piecePlayerOne);
            this.playerTwo.addPieces(piecePlayerTwo);
        }

        //Création des autres pièces
        for (int i = 0; i < 8; i++) {
            APiece piecePlayerOne = PieceFactory.create(types[i].toString(), Color.WHITE, 7-i, 7);
            APiece piecePlayerTwo = PieceFactory.create(types[i].toString(), Color.BLACK, i, 0);
            this.playerOne.addPieces(piecePlayerOne);
            this.playerTwo.addPieces(piecePlayerTwo);
        }
    }

    /**
     * Retourne le joueur qui jouera après ce tour.
     *
     * @return Color opposée à currentPlayer
     */
    public Player getNextPlayer() {
        return this.currentPlayer == this.playerOne ? this.playerTwo: this.playerOne;
    }

    /**
     * Vérifie si le joueur actuellement actif est en échec.
     *
     * @return true si le joueur est en échec
     */
    public boolean isCurrentPlayerInCheck() {
        return isPlayerInCheck(this.currentPlayer);
    }

    /**
     * Définit l’état d’échec pour un joueur.
     *
     * @param //TODO
     * @param isInCheck true si ce joueur est en échec
     */
    public void setPlayerInCheck(Player player, boolean isInCheck) {
        if (player == this.playerOne) {
            this.playerOne.setInCheck(isInCheck);
        } else if (player == playerTwo) {
            this.playerOne.setInCheck(isInCheck);
        }
    }

    /**
     * Vérifie si un joueur spécifique est en échec.
     *
     * @param //TODO
     * @return true si ce joueur est en échec
     */
    public boolean isPlayerInCheck(Player player) {
        return player == this.playerOne ? this.playerOne.isInCheck() : this.playerTwo.isInCheck();
    }

    /**
     * Réinitialise le manager à son état initial.
     */
    public void reset() {
        this.currentPlayer = this.playerOne;
        this.playerOne.setInCheck(false);
        this.playerTwo.setInCheck(false);
    }
}
