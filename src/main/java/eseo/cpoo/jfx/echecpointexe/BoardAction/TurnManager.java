package eseo.cpoo.jfx.echecpointexe.BoardAction;

import javafx.scene.paint.Color;

/**
 * Gère les tours de jeu entre les deux joueurs.
 * Suit l'état du joueur actif et s'il est en échec.
 */
public class TurnManager {

    private Color currentPlayer;
    private boolean whiteInCheck;
    private boolean blackInCheck;

    public TurnManager() {
        this.currentPlayer = Color.WHITE;
        this.whiteInCheck = false;
        this.blackInCheck = false;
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
    public Color getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Retourne le joueur qui jouera après ce tour.
     *
     * @return Color opposée à currentPlayer
     */
    public Color getNextPlayer() {
        return currentPlayer.equals(Color.WHITE) ? Color.BLACK : Color.WHITE;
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
            whiteInCheck = isInCheck;
        } else if (playerColor.equals(Color.BLACK)) {
            blackInCheck = isInCheck;
        }
    }

    /**
     * Vérifie si un joueur spécifique est en échec.
     *
     * @param playerColor Couleur du joueur
     * @return true si ce joueur est en échec
     */
    public boolean isPlayerInCheck(Color playerColor) {
        return playerColor.equals(Color.WHITE) ? whiteInCheck : blackInCheck;
    }

    /**
     * Réinitialise le manager à son état initial.
     */
    public void reset() {
        currentPlayer = Color.WHITE;
        whiteInCheck = false;
        blackInCheck = false;
    }
}
