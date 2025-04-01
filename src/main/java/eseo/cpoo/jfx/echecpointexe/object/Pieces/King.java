package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class King extends Piece {

    private ArrayList<Point2D.Float> allNextPositions;

    public King() {
        super(true, "eseo/cpoo/jfx/demo/images/Chess_king_black.png");
        this.setType("king");
        this.allNextPositions = new ArrayList<>();
    }

    @Override
    public boolean isMoveValid(int startX, int startY, int endX, int endY) {
        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);
        return dx <= 1 && dy <= 1;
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

    public boolean canMove(Point2D.Float from, Point2D.Float to, Piece[][] board) {
        float dx = Math.abs(from.x - to.x);
        float dy = Math.abs(from.y - to.y);

        // Reine = diagonale OU ligne OU colonne
        if (dx == dy || from.x == to.x || from.y == to.y) {
            return pathIsClear(from, to, board);
        }
        return false;
    }

    private boolean pathIsClear(Point2D.Float from, Point2D.Float to, Piece[][] board) {
        int dx = Integer.signum((int)(to.x - from.x));
        int dy = Integer.signum((int)(to.y - from.y));
        int x = (int) from.x + dx;
        int y = (int) from.y + dy;

        while (x != (int) to.x || y != (int) to.y) {
            if (board[y][x] != null) return false;
            x += dx;
            y += dy;
        }
        return board[(int)to.y][(int)to.x] == null;
    }

    @Override
    public boolean canCapture() {
        return false;
    }
}
