package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    private APiece[][] board;
    private Pawn whitePawn;
    private Pawn blackPawn;

    @BeforeEach
    void setUp() {
        board = new APiece[8][8];
        whitePawn = new Pawn(Color.WHITE, 4, 6);  // ligne 6 vers 5 ou 4
        blackPawn = new Pawn(Color.BLACK, 3, 1);  // ligne 1 vers 2 ou 3
        board[6][4] = whitePawn;
        board[1][3] = blackPawn;
    }

    @Test
    void testWhitePawnInitialMoves() {
        whitePawn.findValidDestinations(board);
        List<Point2D> moves = whitePawn.getValidDestinations();

        assertTrue(moves.contains(new Point2D(4, 5)), "Le pion blanc doit pouvoir avancer d'une case");
        assertTrue(moves.contains(new Point2D(4, 4)), "Le pion blanc doit pouvoir avancer de deux cases");
    }

    @Test
    void testBlackPawnInitialMoves() {
        blackPawn.findValidDestinations(board);
        List<Point2D> moves = blackPawn.getValidDestinations();

        assertTrue(moves.contains(new Point2D(3, 2)), "Le pion noir doit pouvoir avancer d'une case");
        assertTrue(moves.contains(new Point2D(3, 3)), "Le pion noir doit pouvoir avancer de deux cases");
    }

    @Test
    void testBlockedForwardMove() {
        board[5][4] = new Pawn(Color.BLACK, 4, 5);  // bloque le pion blanc
        whitePawn.findValidDestinations(board);
        List<Point2D> moves = whitePawn.getValidDestinations();

        assertFalse(moves.contains(new Point2D(4, 5)), "Le pion ne doit pas avancer si une pièce le bloque");
        assertFalse(moves.contains(new Point2D(4, 4)), "Le pion ne doit pas avancer de deux cases si bloqué");
    }

    @Test
    void testCaptureMoves() {
        board[5][3] = new Pawn(Color.BLACK, 3, 5);  // ennemi en diagonale gauche
        board[5][5] = new Pawn(Color.BLACK, 5, 5);  // ennemi en diagonale droite
        whitePawn.findValidDestinations(board);
        List<Point2D> moves = whitePawn.getValidDestinations();

        assertTrue(moves.contains(new Point2D(3, 5)), "Le pion blanc doit capturer à gauche");
        assertTrue(moves.contains(new Point2D(5, 5)), "Le pion blanc doit capturer à droite");
    }

    @Test
    void testCannotCaptureAlly() {
        board[5][3] = new Pawn(Color.WHITE, 3, 5);  // allié en diagonale
        whitePawn.findValidDestinations(board);
        List<Point2D> moves = whitePawn.getValidDestinations();

        assertFalse(moves.contains(new Point2D(3, 5)), "Le pion ne doit pas capturer une pièce alliée");
    }

    @Test
    void testFirstMoveStateChanges() {
        assertTrue(whitePawn.isFirstMove(), "Le pion doit être au premier mouvement par défaut");
        whitePawn.markAsMoved();
        assertFalse(whitePawn.isFirstMove(), "Le pion ne doit plus être au premier mouvement après markAsMoved()");
    }

    @Test
    void testRenderUrlContainsColor() {
        assertTrue(whitePawn.getRenderUrl().contains("white"), "L'URL du pion blanc doit contenir 'white'");
        assertTrue(blackPawn.getRenderUrl().contains("black"), "L'URL du pion noir doit contenir 'black'");
    }

    @Test
    void testPawnTypeAndColor() {
        assertEquals("pawn", whitePawn.getType(), "Le type de la pièce doit être 'pawn'");
        assertEquals(Color.WHITE, whitePawn.getColor(), "La couleur doit être blanche");
    }
}
