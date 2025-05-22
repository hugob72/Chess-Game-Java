package eseo.cpoo.jfx.echecpointexe.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class APieceTest {

    private APiece piece;
    private APiece[][] board;

    static class TestPiece extends APiece {
        public TestPiece(Color color, int x, int y) {
            super("Test");
            this.setColor(color);
            this.setPosition(new Point2D(x, y));
        }

        @Override
        public void calculateDestinations(APiece[][] board) {
            // Ajoute 2 destinations bidons pour le test
            addDestination(getX() + 1, getY());
            addDestination(getX(), getY() + 1);
        }
    }

    @BeforeEach
    void setUp() {
        piece = new TestPiece(Color.WHITE, 3, 3);
        board = new APiece[8][8];
        board[3][3] = piece;
    }

    @Test
    void testGettersAndSetters() {
        piece.setType("Pawn");
        assertEquals("Pawn", piece.getType());

        piece.setColor(Color.BLACK);
        assertEquals(Color.BLACK, piece.getColor());

        piece.setRenderUrl("path/to/image.png");
        assertEquals("path/to/image.png", piece.getRenderUrl());

        piece.setPosition(new Point2D(4, 5));
        assertEquals(4, piece.getX());
        assertEquals(5, piece.getY());
    }

    @Test
    void testFindValidDestinations() {
        piece.findValidDestinations(board);
        List<Point2D> destinations = piece.getValidDestinations();

        assertEquals(2, destinations.size());
        assertTrue(destinations.contains(new Point2D(4, 3)));
        assertTrue(destinations.contains(new Point2D(3, 4)));
    }

    @Test
    void testAddDestinationBoundsCheck() {
        piece.addDestination(-1, -1); // hors limites
        piece.addDestination(7, 7);   // dans limites

        assertEquals(1, piece.getValidDestinations().size());
        assertEquals(new Point2D(7, 7), piece.getValidDestinations().get(0));
    }

    @Test
    void testIsFree() {
        assertTrue(piece.isFree(4, 4, board));
        board[4][4] = new TestPiece(Color.BLACK, 4, 4);
        assertFalse(piece.isFree(4, 4, board));
        assertFalse(piece.isFree(8, 8, board)); // hors limites
    }

    @Test
    void testCanCapture() {
        board[4][4] = new TestPiece(Color.BLACK, 4, 4);
        assertTrue(piece.canCapture(4, 4, board));
        board[5][5] = new TestPiece(Color.WHITE, 5, 5);
        assertFalse(piece.canCapture(5, 5, board));
        assertFalse(piece.canCapture(8, 8, board)); // hors limites
    }

    @Test
    void testTryCaptureSuccess() {
        APiece enemy = new TestPiece(Color.BLACK, 4, 4);
        board[4][4] = enemy;

        boolean success = APiece.tryCapture(board, 3, 3, 4, 4);
        assertTrue(success);
        assertNull(board[3][3]);
        assertEquals(piece, board[4][4]);
    }

    @Test
    void testTryCaptureFailureSameColor() {
        board[4][4] = new TestPiece(Color.WHITE, 4, 4);
        assertFalse(APiece.tryCapture(board, 3, 3, 4, 4));
    }

    @Test
    void testTryCaptureMissingTarget() {
        assertFalse(APiece.tryCapture(board, 3, 3, 4, 4)); // rien à 4,4
    }

    @Test
    void testTryCaptureIllegalKing() {
        APiece king = new TestPiece(Color.BLACK, 4, 4) {
            @Override public String getType() {
                return "King";
            }
        };
        board[4][4] = king;
        assertFalse(APiece.tryCapture(board, 3, 3, 4, 4));
    }

    @Test
    void testIsPawnDetection() {
        piece.setType("Pawn");
        assertTrue(piece.isPawn());

        piece.setType("Rook");
        assertFalse(piece.isPawn());
    }

    @Test
    void testAddLineMovesStopsAtEnemy() {
        // Ajoute une pièce ennemie sur le chemin
        board[3][5] = new TestPiece(Color.BLACK, 5, 3);
        piece.addLineMoves(board, 1, 0); // vers la droite

        List<Point2D> moves = piece.getValidDestinations();
        assertEquals(2, moves.size());
        assertTrue(moves.contains(new Point2D(4, 3)));
        assertTrue(moves.contains(new Point2D(5, 3)));
    }

    @Test
    void testAddLineMovesStopsAtAlly() {
        board[3][5] = new TestPiece(Color.WHITE, 5, 3);
        piece.addLineMoves(board, 1, 0);

        List<Point2D> moves = piece.getValidDestinations();
        assertEquals(1, moves.size());
        assertEquals(new Point2D(4, 3), moves.get(0));
    }
}
