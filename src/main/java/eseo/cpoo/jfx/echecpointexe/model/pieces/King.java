package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

/**
 * Représente le roi dans le jeu d'échecs.
 * Le roi se déplace d'une case dans toutes les directions.
 * Fournit également des méthodes statiques pour vérifier les états : échec, mat, pat.
 */
public class King extends APiece {

    public King(Color color) {
        super("king");
        this.setColor(color);
        String colorName = (Color.BLACK.equals(color)) ? "black" : "white";
        this.setRenderUrl("/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_king_" + colorName + ".png");
    }

    /**
     * Calcule les destinations possibles du roi : une case dans toutes les directions.
     */
    @Override
    public void calculateDestinations(APiece[][] board) {
        int x = getX();
        int y = getY();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if (isFree(nx, ny, board) || canCapture(nx, ny, board)) {
                    addDestination(nx, ny);
                }
            }
        }
    }

    // === Méthodes statiques fusionnées depuis KingDetector ===

    public static boolean isCheck(APiece[][] board, Color kingColor) {
        Point2D kingPosition = findKing(board, kingColor);
        if (kingPosition == null) {
            System.out.println("❌ ERREUR : Le roi " + (kingColor == Color.WHITE ? "blanc" : "noir") + " est absent du plateau !");
            return true;
        }

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && !piece.getColor().equals(kingColor)) {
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

    public static boolean isCheckMate(APiece[][] board, Color playerColor) {
        if (!isCheck(board, playerColor)) return false;

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getColor().equals(playerColor)) {
                    Point2D from = piece.getPosition();
                    piece.findValidDestinations(board);
                    for (Point2D to : piece.getValidDestinations()) {
                        if (wouldEscapeCheck(board, piece, from, to, playerColor)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean isStalemate(APiece[][] board, Color playerColor) {
        if (isCheck(board, playerColor)) return false;

        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getColor().equals(playerColor)) {
                    Point2D from = piece.getPosition();
                    piece.findValidDestinations(board);
                    for (Point2D to : piece.getValidDestinations()) {
                        if (wouldEscapeCheck(board, piece, from, to, playerColor)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean canCastle(APiece[][] board, Color kingColor, boolean kingSide) {
        // Placeholder — à implémenter selon ta logique de roque
        return false;
    }

    // === Méthodes utilitaires internes ===

    private static boolean wouldEscapeCheck(APiece[][] board, APiece piece, Point2D from, Point2D to, Color playerColor) {
        int fromX = (int) from.getX();
        int fromY = (int) from.getY();
        int toX = (int) to.getX();
        int toY = (int) to.getY();

        APiece backup = board[toY][toX];
        board[toY][toX] = piece;
        board[fromY][fromX] = null;
        piece.setPosition(new Point2D(toX, toY));

        boolean inCheck = isCheck(board, playerColor);

        // rollback
        board[fromY][fromX] = piece;
        board[toY][toX] = backup;
        piece.setPosition(from);

        return !inCheck;
    }

    private static Point2D findKing(APiece[][] board, Color color) {
        for (APiece[] row : board) {
            for (APiece piece : row) {
                if (piece != null && piece.getType().equalsIgnoreCase("King") && piece.getColor().equals(color)) {
                    return piece.getPosition();
                }
            }
        }
        return null;
    }
}
