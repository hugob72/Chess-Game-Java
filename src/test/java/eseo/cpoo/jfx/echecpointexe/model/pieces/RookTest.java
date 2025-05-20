package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RookTest {

    private Rook whiteRook;
    private Rook blackRook;
    private APiece[][] board;

    @BeforeEach
    public void setUp() {
        board = new APiece[8][8];
        whiteRook = new Rook(Color.WHITE, 4, 4);
        blackRook = new Rook(Color.BLACK, 0, 0);
        board[4][4] = whiteRook;
        board[0][0] = blackRook;
    }

    @Test
    public void testRookStraightMovesOnEmptyBoard() {
        whiteRook.findValidDestinations(board);
        List<Point2D> moves = whiteRook.getValidDestinations();

        // La tour peut aller dans 4 directions tant qu'elle n'est pas bloquée
        assertTrue(moves.contains(new Point2D(3, 4))); // gauche
        assertTrue(moves.contains(new Point2D(5, 4))); // droite
        assertTrue(moves.contains(new Point2D(4, 3))); // haut
        assertTrue(moves.contains(new Point2D(4, 5))); // bas
    }

    @Test
    public void testRookBlockedByAlly() {
        board[4][5] = new Rook(Color.WHITE, 5, 4); // bloque vers la droite
        whiteRook.findValidDestinations(board);
        List<Point2D> moves = whiteRook.getValidDestinations();

        assertFalse(moves.contains(new Point2D(5, 4)), "La tour ne doit pas pouvoir capturer une pièce alliée");
    }

    @Test
    public void testRookCanCaptureEnemy() {
        board[4][5] = new Rook(Color.BLACK, 5, 4); // ennemi à droite
        whiteRook.findValidDestinations(board);
        List<Point2D> moves = whiteRook.getValidDestinations();

        assertTrue(moves.contains(new Point2D(5, 4)), "La tour doit pouvoir capturer une pièce ennemie");
    }

    @Test
    public void testRookStopsAfterCapture() {
        board[4][5] = new Rook(Color.BLACK, 5, 4);
        board[4][6] = new Rook(Color.BLACK, 6, 4); // devrait être inaccessible car après 5,4

        whiteRook.findValidDestinations(board);
        List<Point2D> moves = whiteRook.getValidDestinations();

        assertTrue(moves.contains(new Point2D(5, 4)), "La tour doit pouvoir capturer à (5,4)");
        assertFalse(moves.contains(new Point2D(6, 4)), "La tour ne doit pas pouvoir passer à travers (5,4)");
    }

    @Test
    public void testRenderUrlFormat() {
        String expected = "/eseo/cpoo/jfx/echecpointexe/images/pieces/setOne/Chess_rook_white.png";
        assertEquals(expected, whiteRook.getRenderUrl());
    }
}
