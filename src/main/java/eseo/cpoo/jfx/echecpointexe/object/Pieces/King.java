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
}
