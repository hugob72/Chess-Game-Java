package eseo.cpoo.jfx.echecpointexe.object.Pieces;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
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
        this.setType("pawn");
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
    public boolean isMoveValid(int startX, int startY, int endX, int endY) {
        int direction = getColor().toString().equals("WHITE") ? -1 : 1;
        int dx = endX - startX;
        int dy = endY - startY;

        if (dx == 0 && dy == direction) return true; // move forward
        if (dx == 0 && dy == 2 * direction && (startY == 1 || startY == 6)) return true; // first double step
        if (Math.abs(dx) == 1 && dy == direction) return true; // capture (to refine)

        return false;
    }


    @Override
    public boolean canCapture() {
        // Logique de capture à implémenter
        return false;
    }
}
