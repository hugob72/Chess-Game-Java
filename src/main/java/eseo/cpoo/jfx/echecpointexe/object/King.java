package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.code.Pieces.Piece;

import java.awt.geom.Point2D;
import java.util.ArrayList;

public class King extends Piece {

    private ArrayList<Point2D.Float> allNextPositions;

    public King() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_king_black.png");
        this.allNextPositions = new ArrayList<>();
    }

    public void calculateAllNextPositions() {
        allNextPositions.clear();
        Point2D.Float current = getPosition();
        float x = current.x;
        float y = current.y;

        // King: toutes les directions sur une seule case
        for (float dx = -1; dx <= 1; dx++) {
            for (float dy = -1; dy <= 1; dy++) {
                if (dx != 0 || dy != 0) {
                    allNextPositions.add(new Point2D.Float(x + dx, y + dy));
                }
            }
        }
    }

    @Override
    public boolean isCaptured() {
        return false;
    }

    @Override
    public boolean canMove() {
        return !allNextPositions.isEmpty();
    }

    @Override
    public boolean canCapture() {
        return false;
    }
}
