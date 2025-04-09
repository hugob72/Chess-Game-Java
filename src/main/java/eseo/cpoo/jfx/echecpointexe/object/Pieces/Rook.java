package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

/**
 * Représente une tour dans le jeu d'échecs.
 * La tour peut se déplacer en ligne droite horizontalement ou verticalement,
 * tant que le chemin est libre.
 *
 * Les mouvements sont calculés dynamiquement via la classe Movable.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 07/04/2025
 */

public class Rook extends Piece {

    public Rook(Color color) {
        super("rook");
        this.setColor(color);
        this.setRenderUrl();
    }
    @Override
    public void calculateDestinations(Piece[][] board) {
        addLineMoves(board, 1, 0);   // →
        addLineMoves(board, -1, 0);  // ←
        addLineMoves(board, 0, 1);   // ↓
        addLineMoves(board, 0, -1);  // ↑
    }
}
