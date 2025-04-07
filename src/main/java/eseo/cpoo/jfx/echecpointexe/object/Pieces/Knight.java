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

    // Aucun besoin de isMoveValid car Movable s’en occupe
}
