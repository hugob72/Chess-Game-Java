package eseo.cpoo.jfx.echecpointexe.object;

import eseo.cpoo.jfx.code.Pieces.Piece;

import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Knight extends Piece {

    private ArrayList<Point2D.Float> allNextPositions;

    public Knight() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_knight_black.png");
        this.allNextPositions = new ArrayList<>();
    }

    public void calculateAllNextPositions() {
        allNextPositions.clear();
        Point2D.Float current = getPosition();
        float x = current.x;
        float y = current.y;

        float[][] moves = {
                {1, 2}, {2, 1}, {2, -1}, {1, -2},
                {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}
        };

        for (float[] move : moves) {
            allNextPositions.add(new Point2D.Float(x + move[0], y + move[1]));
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
