package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BishopTest {

    private Bishop bishop;
    private APiece[][] board;

    @BeforeEach
    public void setUp() {
        bishop = new Bishop(Color.WHITE, 3, 3);
        board = new APiece[8][8];
        board[3][3] = bishop;
    }

    @Test
    public void testTypeAndColorAndRenderUrl() {
        assertEquals("bishop", bishop.getType());
        assertEquals(Color.WHITE, bishop.getColor());
        assertTrue(bishop.getRenderUrl().contains("Chess_bishop_white.png"));
    }

    @Test
    public void testCalculateDestinations_FreeBoard() {
        bishop.findValidDestinations(board);
        List<Point2D> moves = bishop.getValidDestinations();

        // Le fou peut aller dans les 4 diagonales jusqu’à la bordure
        assertTrue(moves.contains(new Point2D(4, 4)));
        assertTrue(moves.contains(new Point2D(5, 5)));
        assertTrue(moves.contains(new Point2D(6, 6)));
        assertTrue(moves.contains(new Point2D(2, 4)));
        assertTrue(moves.contains(new Point2D(1, 5)));
        assertTrue(moves.contains(new Point2D(0, 6)));
        assertTrue(moves.contains(new Point2D(4, 2)));
        assertTrue(moves.contains(new Point2D(5, 1)));
        assertTrue(moves.contains(new Point2D(6, 0)));
        assertTrue(moves.contains(new Point2D(2, 2)));
        assertTrue(moves.contains(new Point2D(1, 1)));
        assertTrue(moves.contains(new Point2D(0, 0)));

        assertEquals(13, moves.size(), "Le fou devrait avoir 13 mouvements diagonaux depuis (3,3)");
    }

    @Test
    public void testCalculateDestinations_BlockedByAlly() {
        board[4][4] = new Bishop(Color.WHITE, 4, 4); // bloque ↘
        bishop.findValidDestinations(board);
        List<Point2D> moves = bishop.getValidDestinations();

        assertFalse(moves.contains(new Point2D(4, 4)), "Ne doit pas inclure une case occupée par un allié");
        assertFalse(moves.contains(new Point2D(5, 5)), "Ne doit pas dépasser un allié");
    }

    @Test
    public void testCalculateDestinations_CaptureEnemy() {
        board[4][4] = new Bishop(Color.BLACK, 4, 4); // capture possible ↘
        bishop.findValidDestinations(board);
        List<Point2D> moves = bishop.getValidDestinations();

        assertTrue(moves.contains(new Point2D(4, 4)), "Doit inclure une capture ennemie");
        assertFalse(moves.contains(new Point2D(5, 5)), "Ne doit pas dépasser une pièce capturable");
    }

    @Test
    public void testPositionAccessors() {
        assertEquals(3, bishop.getX());
        assertEquals(3, bishop.getY());

        bishop.setPosition(new Point2D(6, 1));
        assertEquals(6, bishop.getX());
        assertEquals(1, bishop.getY());
    }
}
