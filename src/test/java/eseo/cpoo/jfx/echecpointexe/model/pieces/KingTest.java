package eseo.cpoo.jfx.echecpointexe.model.pieces;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KingTest {

    private King whiteKing;
    private King blackKing;
    private APiece[][] board;

    @BeforeEach
    public void setUp() {
        whiteKing = new King(Color.WHITE, 4, 4);
        blackKing = new King(Color.BLACK, 0, 0);
        board = new APiece[8][8];
        board[4][4] = whiteKing;
        board[0][0] = blackKing;
    }

    @Test
    public void testKingMovementOnEmptyBoard() {
        whiteKing.findValidDestinations(board);
        List<Point2D> moves = whiteKing.getValidDestinations();

        assertEquals(8, moves.size(), "Le roi doit avoir 8 mouvements dans une position centrale libre");
        assertTrue(moves.contains(new Point2D(3, 3)));
        assertTrue(moves.contains(new Point2D(4, 3)));
        assertTrue(moves.contains(new Point2D(5, 3)));
        assertTrue(moves.contains(new Point2D(3, 4)));
        assertTrue(moves.contains(new Point2D(5, 4)));
        assertTrue(moves.contains(new Point2D(3, 5)));
        assertTrue(moves.contains(new Point2D(4, 5)));
        assertTrue(moves.contains(new Point2D(5, 5)));
    }

    @Test
    public void testKingBlockedByAllies() {
        board[3][3] = new King(Color.WHITE, 3, 3); // bloc allié
        whiteKing.findValidDestinations(board);
        List<Point2D> moves = whiteKing.getValidDestinations();

        assertFalse(moves.contains(new Point2D(3, 3)), "Ne doit pas inclure une case avec une pièce alliée");
    }

    @Test
    public void testKingCanCaptureEnemy() {
        board[3][3] = new King(Color.BLACK, 3, 3); // ennemi
        whiteKing.findValidDestinations(board);
        List<Point2D> moves = whiteKing.getValidDestinations();

        assertTrue(moves.contains(new Point2D(3, 3)), "Doit pouvoir capturer une pièce ennemie");
    }

    @Test
    public void testIsCheck() {
        APiece threat = new Rook(Color.BLACK, 4, 0); // ligne directe
        board[0][4] = threat;
        assertTrue(whiteKing.isCheck(board), "Le roi doit être en échec");
    }

    @Test
    public void testIsNotInCheck() {
        assertFalse(whiteKing.isCheck(board), "Le roi ne doit pas être en échec");
    }

    @Test
    public void testIsCheckMate() {
        board = new APiece[8][8];
        whiteKing = new King(Color.WHITE, 0, 0);
        board[0][0] = whiteKing;

        // Tour 1 : menace verticale
        board[1][0] = new Rook(Color.BLACK, 0, 1);
        // Tour 2 : empêche fuite horizontale
        board[0][1] = new Rook(Color.BLACK, 1, 0);
        // Diagonale occupée
        board[1][1] = new Rook(Color.BLACK, 1, 1);

        assertTrue(whiteKing.isCheckMate(board), "Le roi doit être en échec et mat");
    }


    @Test
    public void testIsNotCheckMate_EscapePossible() {
        board[3][4] = new Rook(Color.BLACK, 4, 3); // roi peut bouger
        assertFalse(whiteKing.isCheckMate(board), "Pas d'échec et mat car une fuite est possible");
    }

    @Test
    public void testIsStalemate() {
        board = new APiece[8][8];
        whiteKing = new King(Color.WHITE, 0, 0);
        board[0][0] = whiteKing;
        board[2][1] = new Queen(Color.BLACK, 1, 2); // bloque
        board[1][2] = new Rook(Color.BLACK, 2, 1); // bloque
        assertTrue(whiteKing.isStalemate(board), "C'est un pat (stalemate)");
    }

    @Test
    public void testIsNotStalemate_BecauseCheck() {
        board = new APiece[8][8];
        whiteKing = new King(Color.WHITE, 0, 0);
        board[0][0] = whiteKing;
        board[1][1] = new Rook(Color.BLACK, 1, 1); // met en échec
        assertFalse(whiteKing.isStalemate(board), "Pas de pat car le roi est en échec");
    }

    @Test
    public void testCanCastleIsFalse() {
        assertFalse(whiteKing.canCastle(board, Color.WHITE, true), "Le roque n'est pas encore implémenté");
    }

    @Test
    public void testFindKingReturnsCorrectPosition() {
        // Injecte une menace sur le roi pour déclencher un vrai isCheck = true
        board[1][4] = new Rook(Color.BLACK, 4, 1); // sur la même colonne que le roi blanc
        assertTrue(whiteKing.isCheck(board), "Le roi blanc est menacé verticalement donc doit être en échec.");
    }


}
