package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.code.Pieces.Piece;

import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Pawn extends Piece {

    private boolean firstMove;
    private boolean promotion;
    private Point2D.Float nextPos;
    private ArrayList<Point2D.Float> allNextPositions;

    public Pawn() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_pawn_black.png");
        this.firstMove = true;
        this.promotion = false;
        this.nextPos = super.getPosition();
        this.allNextPositions = new ArrayList<>();
    }

    public void calculateAllNextPositions() {
        // TODO : Implémenter la logique de déplacement possible
        // Exemple basique :
        Point2D.Float current = getPosition();
        float x = (float) current.getX();
        float y = (float) current.getY();

        // Avancer d'une case
        allNextPositions.add(new Point2D.Float(x, y + 1));

        // Premier mouvement : avancer de deux cases
        if (firstMove) {
            allNextPositions.add(new Point2D.Float(x, y + 2));
        }

        // Ajout des captures diagonales, etc. (selon couleur)
    }

    @Override
    public boolean isCaptured() {
        // À définir plus tard
        return false;
    }

    @Override
    public boolean canMove() {
        // Logique à implémenter
        return !allNextPositions.isEmpty();
    }

    @Override
    public boolean canCapture() {
        // Logique de capture à implémenter
        return false;
    }
}
