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

    // Tu peux supprimer cette méthode si tu n'en as plus l'usage ailleurs :
    // public boolean isMoveValid(...) { ... }
}
