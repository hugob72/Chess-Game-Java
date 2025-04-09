package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

/**
 * Représente un cavalier dans le jeu d'échecs.
 * Le cavalier se déplace en "L" : deux cases dans une direction et une perpendiculaire.
 *
 * Il est la seule pièce capable de "sauter" au-dessus d'autres pièces.
 *
 * Les mouvements sont gérés via la classe Movable.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 07/04/2025
 */

public class Knight extends Piece {

    public Knight(Color color) {
        super("knight");
        this.setColor(color);
        this.setRenderUrl();
    }

    @Override
    public void calculateDestinations(Piece[][] board) {
        int x = getX();
        int y = getY();

        int[][] moves = {
                {2, 1}, {1, 2}, {-1, 2}, {-2, 1},
                {-2, -1}, {-1, -2}, {1, -2}, {2, -1}
        };

        for (int[] move : moves) {
            int nx = x + move[0];
            int ny = y + move[1];
            if (isFree(nx, ny, board) || canCapture(nx, ny, board)) {
                addDestination(nx, ny);
            }
        }
    }
}
