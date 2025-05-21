package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KnightTest {

    private Knight whiteKnight;
    private APiece[][] board;

    @BeforeEach
    void setUp() {
        whiteKnight = new Knight(Color.WHITE, 4, 4);
        board = new APiece[8][8];
        board[4][4] = whiteKnight;
    }

    @Test
    void testKnightMovesOnEmptyBoard() {
        whiteKnight.findValidDestinations(board);
        List<Point2D> moves = whiteKnight.getValidDestinations();

        assertEquals(8, moves.size(), "Le cavalier doit avoir 8 destinations possibles sur un plateau vide");

        int[][] expectedOffsets = {
                {2, 1}, {1, 2}, {-1, 2}, {-2, 1},
                {-2, -1}, {-1, -2}, {1, -2}, {2, -1}
        };

        for (int[] offset : expectedOffsets) {
            assertTrue(moves.contains(new Point2D(4 + offset[0], 4 + offset[1])),
                    "Le mouvement " + offset[0] + "," + offset[1] + " doit être présent");
        }
    }

    @Test
    void testKnightBlockedByAllies() {
        // Place une pièce alliée sur une case possible
        board[6][5] = new Knight(Color.WHITE, 5, 6);
        whiteKnight.findValidDestinations(board);
        List<Point2D> moves = whiteKnight.getValidDestinations();

        assertFalse(moves.contains(new Point2D(5, 6)), "Le cavalier ne doit pas pouvoir se déplacer sur une pièce alliée");
    }

    @Test
    void testKnightCanCaptureEnemy() {
        // Place une pièce ennemie sur une case possible
        board[6][5] = new Knight(Color.BLACK, 5, 6);
        whiteKnight.findValidDestinations(board);
        List<Point2D> moves = whiteKnight.getValidDestinations();

        assertTrue(moves.contains(new Point2D(5, 6)), "Le cavalier doit pouvoir capturer une pièce ennemie");
    }

    @Test
    void testKnightStaysInBounds() {
        Knight edgeKnight = new Knight(Color.WHITE, 0, 0);
        board = new APiece[8][8];
        board[0][0] = edgeKnight;

        edgeKnight.findValidDestinations(board);
        List<Point2D> moves = edgeKnight.getValidDestinations();

        for (Point2D move : moves) {
            assertTrue(move.getX() >= 0 && move.getX() < 8 && move.getY() >= 0 && move.getY() < 8,
                    "Toutes les destinations doivent être dans les limites du plateau");
        }
    }

    @Test
    void testKnightTypeAndColor() {
        assertEquals("knight", whiteKnight.getType().toLowerCase(), "Le type de la pièce doit être knight");
        assertEquals(Color.WHITE, whiteKnight.getColor(), "La couleur doit être blanche");
    }

    @Test
    void testRenderUrl() {
        assertTrue(whiteKnight.getRenderUrl().contains("Chess_knight_white"),
                "Le chemin de rendu doit contenir le nom de la pièce et la couleur");
    }
}
