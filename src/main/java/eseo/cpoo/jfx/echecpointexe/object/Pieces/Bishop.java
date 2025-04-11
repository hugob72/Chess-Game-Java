package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.APiece;
import javafx.scene.paint.Color;
/**
 * Représente un fou dans le jeu d'échecs.
 * Le fou se déplace uniquement en diagonale, sur des cases de même couleur.
 *
 * Il ne peut pas sauter par-dessus d'autres pièces.
 * Les déplacements sont calculés dynamiquement via la logique Movable.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 07/04/2025
 */

public class Bishop extends APiece {

    public Bishop(Color color) {
        super("bishop");
        this.setColor(color);
        this.setRenderUrl();
    }

    @Override
    public void calculateDestinations(APiece[][] board) {
        addLineMoves(board, 1, 1);   // ↘
        addLineMoves(board, -1, 1);  // ↙
        addLineMoves(board, 1, -1);  // ↗
        addLineMoves(board, -1, -1); // ↖
    }
}
