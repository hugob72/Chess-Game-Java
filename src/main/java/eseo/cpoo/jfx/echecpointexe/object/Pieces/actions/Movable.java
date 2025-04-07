package eseo.cpoo.jfx.echecpointexe.object.Pieces.actions;

import eseo.cpoo.jfx.echecpointexe.object.Piece;
import javafx.scene.paint.Color;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Movable {
    private final String pieceType;
    private final List<Point> validDestinations = new ArrayList<>();

    public Movable(String pieceType) {
        this.pieceType = pieceType;
    }

    public List<Point> getValidDestinations() {
        return validDestinations;
    }

    public void clearDestinations() {
        validDestinations.clear();
    }

    public void addDestination(int x, int y) {
        validDestinations.add(new Point(x, y));
    }

    private void calculateAs(String type, Piece piece, int x, int y, Piece[][] board) {
        Movable temp = new Movable(type);
        temp.calculateDestinations(piece, x, y, board);
        validDestinations.addAll(temp.getValidDestinations());
    }


    public void calculateDestinations(Piece piece, int x, int y, Piece[][] board) {
        clearDestinations();

        Color color = piece.getColor();
        boolean isWhite = color != null && color.equals(Color.WHITE);

        switch (pieceType) {
            case "pawn" -> {
                int dir = isWhite ? -1 : 1;

                // Une case devant
                if (isFree(x, y + dir, board)) {
                    addDestination(x, y + dir);

                    // Deux cases devant au premier coup
                    if (piece instanceof eseo.cpoo.jfx.echecpointexe.object.Pieces.Pawn pawn
                            && pawn.isFirstMove()
                            && isFree(x, y + 2 * dir, board)) {
                        addDestination(x, y + 2 * dir);
                    }
                }

                // Capture diagonale gauche
                if (canCapture(piece, x - 1, y + dir, board)) {
                    addDestination(x - 1, y + dir);
                }

                // Capture diagonale droite
                if (canCapture(piece, x + 1, y + dir, board)) {
                    addDestination(x + 1, y + dir);
                }
            }

            case "rook" -> {
                addLine(piece, board, x, y, 1, 0);   // droite
                addLine(piece, board, x, y, -1, 0);  // gauche
                addLine(piece, board, x, y, 0, 1);   // bas
                addLine(piece, board, x, y, 0, -1);  // haut
            }

            case "bishop" -> {
                addLine(piece, board, x, y, 1, 1);    // bas droite
                addLine(piece, board, x, y, -1, 1);   // bas gauche
                addLine(piece, board, x, y, 1, -1);   // haut droite
                addLine(piece, board, x, y, -1, -1);  // haut gauche
            }

            case "queen" -> {
                // Reine = tour + fou
                calculateAs("rook", piece, x, y, board);
                calculateAs("bishop", piece, x, y, board);
            }

            case "king" -> {
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        if (dx == 0 && dy == 0) continue;
                        int nx = x + dx;
                        int ny = y + dy;

                        if (isFree(nx, ny, board) || canCapture(piece, nx, ny, board)) {
                            addDestination(nx, ny);
                        }
                    }
                }
            }

            case "knight" -> {
                int[][] moves = {
                        {2, 1}, {1, 2}, {-1, 2}, {-2, 1},
                        {-2, -1}, {-1, -2}, {1, -2}, {2, -1}
                };

                for (int[] move : moves) {
                    int nx = x + move[0];
                    int ny = y + move[1];

                    if (isFree(nx, ny, board) || canCapture(piece, nx, ny, board)) {
                        addDestination(nx, ny);
                    }
                }
            }
        }
    }


    private boolean isFree(int x, int y, Piece[][] board) {
        return isInBounds(x, y) && board[y][x] == null;
    }

    private boolean canCapture(Piece current, int x, int y, Piece[][] board) {
        return isInBounds(x, y)
                && board[y][x] != null
                && !board[y][x].getColor().equals(current.getColor());
    }

    private boolean isInBounds(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }

    private void addLine(Piece piece, Piece[][] board, int x, int y, int dx, int dy) {
        int nx = x + dx;
        int ny = y + dy;

        while (isInBounds(nx, ny)) {
            if (board[ny][nx] == null) {
                addDestination(nx, ny);
            } else {
                if (!board[ny][nx].getColor().equals(piece.getColor())) {
                    addDestination(nx, ny); // capture
                }
                break; // bloqué
            }
            nx += dx;
            ny += dy;
        }
    }

}
