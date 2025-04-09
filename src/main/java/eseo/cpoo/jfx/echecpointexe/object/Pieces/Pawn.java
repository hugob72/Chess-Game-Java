package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

/**
 * Représente un pion dans le jeu d'échecs.
 * Le pion avance tout droit (une ou deux cases au premier coup),
 * et capture en diagonale.
 *
 * Gère également le statut de premier mouvement,
 * nécessaire pour permettre l'avancée de deux cases.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 07/04/2025
 */

public class Pawn extends Piece {

    private boolean isFirstMove = true;

    public Pawn(Color color) {
        super("pawn");
        this.setColor(color);
        this.setRenderUrl();
    }

    public boolean isFirstMove() {
        return isFirstMove;
    }

    public void setFirstMove(boolean firstMove) {
        this.isFirstMove = firstMove;
    }


    @Override
    public void calculateDestinations(Piece[][] board) {
        int x = getX();
        int y = getY();
        int dir = getColor().equals(Color.WHITE) ? -1 : 1;

        // Avancer d'une case
        if (isFree(x, y + dir, board)) {
            addDestination(x, y + dir);

            // Deux cases au premier tour
            if (isFirstMove && isFree(x, y + 2 * dir, board)) {
                addDestination(x, y + 2 * dir);
            }
        }

        // Capture diagonale gauche
        if (canCapture(x - 1, y + dir, board)) {
            addDestination(x - 1, y + dir);
        }

        // Capture diagonale droite
        if (canCapture(x + 1, y + dir, board)) {
            addDestination(x + 1, y + dir);
        }
    }
}
