package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QueenTest {

    private APiece[][] board;
    private Queen queen;

    @BeforeEach
    void setUp() {
        board = new APiece[8][8];
        queen = new Queen(Color.WHITE, 3, 3);
        board[3][3] = queen;
    }

    @Test
    void testUnobstructedQueenMoves() {
        queen.findValidDestinations(board);
        List<Point2D> moves = queen.getValidDestinations();

        // Test quelques directions (diagonales + lignes)
        assertTrue(moves.contains(new Point2D(3, 0)), "Doit pouvoir aller en haut (3,0)");
        assertTrue(moves.contains(new Point2D(3, 7)), "Doit pouvoir aller en bas (3,7)");
        assertTrue(moves.contains(new Point2D(0, 3)), "Doit pouvoir aller à gauche (0,3)");
        assertTrue(moves.contains(new Point2D(7, 3)), "Doit pouvoir aller à droite (7,3)");
        assertTrue(moves.contains(new Point2D(0, 0)), "Doit pouvoir aller en diagonale haut-gauche");
        assertTrue(moves.contains(new Point2D(6, 6)), "Doit pouvoir aller en diagonale bas-droite");

        // Total de mouvements possibles dans un espace vide autour
        assertEquals(27, moves.size(), "La reine devrait avoir 27 mouvements possibles dans un espace vide.");
    }

    @Test
    void testBlockedByAlly() {
        board[3][5] = new Queen(Color.WHITE, 5, 3); // pièce alliée à droite
        queen.findValidDestinations(board);
        List<Point2D> moves = queen.getValidDestinations();

        assertFalse(moves.contains(new Point2D(5, 3)), "Ne doit pas pouvoir capturer une pièce alliée");
        assertTrue(moves.contains(new Point2D(4, 3)), "Doit pouvoir aller juste avant la pièce alliée");
    }

    @Test
    void testCaptureEnemy() {
        board[3][5] = new Queen(Color.BLACK, 5, 3); // pièce ennemie à droite
        queen.findValidDestinations(board);
        List<Point2D> moves = queen.getValidDestinations();

        assertTrue(moves.contains(new Point2D(5, 3)), "Doit pouvoir capturer une pièce ennemie");
    }

    @Test
    void testRenderUrl() {
        assertTrue(queen.getRenderUrl().contains("white"), "L'URL doit contenir 'white' pour la reine blanche");
    }

    @Test
    void testGetTypeAndColor() {
        assertEquals("queen", queen.getType(), "Le type doit être 'queen'");
        assertEquals(Color.WHITE, queen.getColor(), "La couleur doit être blanche");
    }
}
