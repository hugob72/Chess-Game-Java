package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

/**
 * @brief Représente le roi dans le jeu d'échecs.
 * Se déplace d'une case dans toutes les directions.
 */
public class King extends Piece {

    public King(Color color) {
        super("king");
        this.setColor(color);
        this.setRenderUrl();
    }
    @Override
    public void calculateDestinations(Piece[][] board) {
        int x = getX();
        int y = getY();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if (isFree(nx, ny, board) || canCapture(nx, ny, board)) {
                    addDestination(nx, ny);
                }
            }
        }
    }
}
