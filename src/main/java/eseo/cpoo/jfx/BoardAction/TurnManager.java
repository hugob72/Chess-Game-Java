package eseo.cpoo.jfx.BoardAction;

import javafx.scene.paint.Color;
import eseo.cpoo.jfx.echecpointexe.object.Piece;

public class TurnManager {

    private Color currentPlayer;   // Joueur actif : Color.WHITE ou Color.BLACK
    private boolean whiteInCheck = false;
    private boolean blackInCheck = false;

    public TurnManager() {
        this.currentPlayer = Color.WHITE; // Le joueur blanc commence
    }

    /**
     * Passe au joueur suivant.
     */
    public void nextTurn() {
        currentPlayer = currentPlayer.equals(Color.WHITE) ? Color.BLACK : Color.WHITE;
    }

    /**
     * @return Le joueur dont c'est le tour (Color.WHITE ou Color.BLACK)
     */
    public Color getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Détermine si le joueur en cours est en échec.
     * @return true si le joueur actif est en échec
     */
    public boolean isCurrentPlayerInCheck() {
        return currentPlayer.equals(Color.WHITE) ? whiteInCheck : blackInCheck;
    }

    /**
     * Définit l’état d’échec pour un joueur.
     * @param playerColor La couleur du joueur
     * @param isInCheck true si ce joueur est en échec
     */
    public void setPlayerInCheck(Color playerColor, boolean isInCheck) {
        if (playerColor.equals(Color.WHITE)) {
            whiteInCheck = isInCheck;
        } else if (playerColor.equals(Color.BLACK)) {
            blackInCheck = isInCheck;
        }
    }

    /**
     * @param playerColor la couleur
     * @return true si ce joueur est en échec
     */
    public boolean isPlayerInCheck(Color playerColor) {
        return playerColor.equals(Color.WHITE) ? whiteInCheck : blackInCheck;
    }
}
