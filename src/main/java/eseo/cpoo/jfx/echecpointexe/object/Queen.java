package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.code.Pieces.Piece;

import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Queen extends Piece {

    private ArrayList<Point2D.Float> allNextPositions;

    public Queen() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_queen_black.png");
        this.allNextPositions = new ArrayList<>();
    }

    public void calculateAllNextPositions() {
        allNextPositions.clear();
        Point2D.Float current = getPosition();
        float x = current.x;
        float y = current.y;

        for (int i = 1; i <= 7; i++) {
            // Rook-like moves
            allNextPositions.add(new Point2D.Float(x + i, y));
            allNextPositions.add(new Point2D.Float(x - i, y));
            allNextPositions.add(new Point2D.Float(x, y + i));
            allNextPositions.add(new Point2D.Float(x, y - i));

            // Bishop-like moves
            allNextPositions.add(new Point2D.Float(x + i, y + i));
            allNextPositions.add(new Point2D.Float(x - i, y + i));
            allNextPositions.add(new Point2D.Float(x + i, y - i));
            allNextPositions.add(new Point2D.Float(x - i, y - i));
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
