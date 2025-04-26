package BoardAction;

import eseo.cpoo.jfx.echecpointexe.BoardAction.KingDetector;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.*;
import eseo.cpoo.jfx.echecpointexe.object.APiece;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KingDetectorTest {

    private final APiece[][] board = new APiece[8][8];

    @Test
    public void testKingNotInCheck() {
        King whiteKing = new King(Color.WHITE);
        whiteKing.setPosition(new Point2D(4, 7));
        board[7][4] = whiteKing;

        assertFalse(KingDetector.isCheck(board, Color.WHITE));
    }

    @Test
    public void testKingInCheckByQueen() {
        King whiteKing = new King(Color.WHITE);
        Queen blackQueen = new Queen(Color.BLACK);

        whiteKing.setPosition(new Point2D(4, 7));
        blackQueen.setPosition(new Point2D(4, 0));

        board[7][4] = whiteKing;
        board[0][4] = blackQueen;

        assertTrue(KingDetector.isCheck(board, Color.WHITE));
    }

    @Test
    public void testKingInCheckMate() {
        // Roi blanc sur h1 (7, 7)
        King whiteKing = new King(Color.WHITE);
        whiteKing.setPosition(new Point2D(7, 7));
        board[7][7] = whiteKing;

        // Reine noire sur g2 (6, 6)
        Queen blackQueen = new Queen(Color.BLACK);
        blackQueen.setPosition(new Point2D(6, 6));
        board[6][6] = blackQueen;

        // Tour noire sur h2 (7, 6)
        Rook blackRook = new Rook(Color.BLACK);
        blackRook.setPosition(new Point2D(7, 6));
        board[6][7] = blackRook;

        assertTrue(KingDetector.isCheckMate(board, Color.WHITE));
    }

    @Test
    public void testKingNotCheckMateBecauseOfBlock() {
        King whiteKing = new King(Color.WHITE);
        Queen blackQueen = new Queen(Color.BLACK);
        Rook whiteRook = new Rook(Color.WHITE);

        whiteKing.setPosition(new Point2D(7, 7));
        blackQueen.setPosition(new Point2D(6, 6));
        whiteRook.setPosition(new Point2D(6, 7));

        board[7][7] = whiteKing;
        board[6][6] = blackQueen;
        board[7][6] = whiteRook;

        assertFalse(KingDetector.isCheckMate(board, Color.WHITE));
    }

    @Test
    public void testStalemate() {
        // Roi noir bloqué mais pas en échec
        King blackKing = new King(Color.BLACK);
        blackKing.setPosition(new Point2D(0, 0));
        board[0][0] = blackKing;

        Queen whiteQueen = new Queen(Color.WHITE);
        whiteQueen.setPosition(new Point2D(2, 1));
        board[1][2] = whiteQueen;

        Rook whiteRook = new Rook(Color.WHITE);
        whiteRook.setPosition(new Point2D(1, 2));
        board[2][1] = whiteRook;

        assertTrue(KingDetector.isStalemate(board, Color.BLACK));
    }

    @Test
    public void testFindKingReturnsNullIfMissing() {
        assertTrue(KingDetector.isCheck(board, Color.WHITE));
    }

    @Test
    public void testCanCastleAlwaysReturnsFalse() {
        assertFalse(KingDetector.canCastle(board, Color.WHITE, true));
        assertFalse(KingDetector.canCastle(board, Color.BLACK, false));
    }
}
