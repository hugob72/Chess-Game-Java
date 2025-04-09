package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

/**
 * Représente la reine dans le jeu d'échecs.
 * Elle combine les mouvements de la tour et du fou :
 * déplacements en ligne droite et en diagonale.
 *
 * C’est la pièce la plus polyvalente sur l’échiquier.
 * La logique de déplacement est gérée par Movable.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 07/04/2025
 */

public class Queen extends Piece {

    public Queen(Color color) {
        super("queen");
        this.setColor(color);
        this.setRenderUrl();
    }

    @Override
    public void calculateDestinations(Piece[][] board) {
        // Tour
        addLineMoves(board, 1, 0);
        addLineMoves(board, -1, 0);
        addLineMoves(board, 0, 1);
        addLineMoves(board, 0, -1);
        // Fou
        addLineMoves(board, 1, 1);
        addLineMoves(board, -1, 1);
        addLineMoves(board, 1, -1);
        addLineMoves(board, -1, -1);
    }




}
