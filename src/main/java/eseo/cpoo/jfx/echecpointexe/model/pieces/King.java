package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

/**
 * @brief Représente le roi dans le jeu d'échecs.
 * Le roi se déplace d'une case dans toutes les directions.
 * Il ne peut pas sauter ni se déplacer dans une case occupée par une pièce alliée.
 *
 * @author Baptiste JOYEZ
 * @date Dernière modification : 10/04/2025
 */
public class King extends APiece {

    public King(Color color, int x, int y) {
        super("king");
        this.setColor(color);
        this.setPosition(new Point2D(x, y));
        String colorName = (Color.BLACK.equals(color)) ? "black" : "white";
        this.setRenderUrl("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_king_" + colorName + ".png");
    }

    /**
     * Calcule les destinations valides du roi en fonction de sa position.
     *
     * @param board Le plateau de jeu actuel.
     */
    @Override
    public void calculateDestinations(APiece[][] board) {
        int x = getX();
        int y = getY();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0){ continue;}
                int nx = x + dx;
                int ny = y + dy;
                if (isFree(nx, ny, board) || canCapture(nx, ny, board)) {
                    addDestination(nx, ny);
                }
            }
        }
    }

    public boolean isCheck(APiece[][] board) {
        Point2D kingPosition = findKing(board);
        if (kingPosition == null) {
            System.out.println("❌ ERREUR : Le roi " + (this.getColor() == Color.WHITE ? "blanc" : "noir") + " est absent du plateau !");
            return true;
        }

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && !piece.getColor().equals(this.getColor())) {
                    piece.findValidDestinations(board);
                    for (Point2D target : piece.getValidDestinations()) {
                        if (target.equals(kingPosition)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isCheckMate(APiece[][] board) {
        if (!isCheck(board)) {
            return false;
        }

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getColor().equals(this.getColor())) {
                    Point2D from = piece.getPosition();
                    piece.findValidDestinations(board);
                    for (Point2D to : piece.getValidDestinations()) {
                        if (wouldEscapeCheck(board, piece, from, to)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean isStalemate(APiece[][] board) {
        if (isCheck(board)) {
            return false;
        }

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getColor().equals(this.getColor())) {
                    Point2D from = piece.getPosition();
                    piece.findValidDestinations(board);
                    for (Point2D to : piece.getValidDestinations()) {
                        if (wouldEscapeCheck(board, piece, from, to)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean canCastle(APiece[][] board, Color kingColor, boolean kingSide) {
        // Placeholder — à implémenter selon ta logique de roque
        return false;
    }

    // === Méthodes utilitaires internes ===

    private boolean wouldEscapeCheck(APiece[][] board, APiece piece, Point2D from, Point2D to) {
        int fromX = (int) from.getX();
        int fromY = (int) from.getY();
        int toX = (int) to.getX();
        int toY = (int) to.getY();

        APiece backup = board[toY][toX];
        board[toY][toX] = piece;
        board[fromY][fromX] = null;
        piece.setPosition(new Point2D(toX, toY));

        boolean inCheck = isCheck(board);

        // rollback
        board[fromY][fromX] = piece;
        board[toY][toX] = backup;
        piece.setPosition(from);

        return !inCheck;
    }

    private Point2D findKing(APiece[][] board) {
        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getType().equalsIgnoreCase("King") && piece.getColor().equals(this.getColor())) {
                    return piece.getPosition();
                }
            }
        }
        return null;
    }

}
