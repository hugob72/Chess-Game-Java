package object;

import eseo.cpoo.jfx.echecpointexe.object.APiece;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.Rook;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class APieceTest {

    @Test
    public void testSetTypeAndGetType() {
        APiece rook = new Rook(Color.BLACK);
        rook.setType("rook");
        assertEquals("rook", rook.getType());
    }

    @Test
    public void testSetAndGetColor() {
        APiece rook = new Rook(Color.WHITE);
        assertEquals(Color.WHITE, rook.getColor());
    }

    @Test
    public void testSetAndGetPosition() {
        APiece rook = new Rook(Color.BLACK);
        Point2D position = new Point2D(0, 0);
        rook.setPosition(position);
        assertEquals(position, rook.getPosition());
        assertEquals(0, rook.getX());
        assertEquals(0, rook.getY());
    }

    @Test
    public void testRenderUrl() {
        APiece rook = new Rook(Color.BLACK);
        rook.setRenderUrl();
        assertTrue(rook.getRenderUrl().contains("Chess_rook_black"));
    }

    @Test
    public void testValidMoveAddLineMoves() {
        APiece[][] board = new APiece[8][8];
        Rook rook = new Rook(Color.WHITE);
        rook.setPosition(new Point2D(4, 4));
        board[4][4] = rook;

        rook.findValidDestinations(board);
        assertFalse(rook.getValidDestinations().isEmpty());
        assertTrue(rook.getValidDestinations().contains(new Point2D(4, 0))); // haut
        assertTrue(rook.getValidDestinations().contains(new Point2D(4, 7))); // bas
    }

    @Test
    public void testTryCapture() {
        APiece[][] board = new APiece[8][8];
        Rook attacker = new Rook(Color.WHITE);
        Rook enemy = new Rook(Color.BLACK);

        attacker.setPosition(new Point2D(0, 0));
        enemy.setPosition(new Point2D(0, 1));

        board[0][0] = attacker;
        board[1][0] = enemy;

        assertTrue(APiece.tryCapture(board, 0, 0, 0, 1));
        assertEquals(attacker, board[1][0]);
        assertNull(board[0][0]);
    }

    @Test
    public void testCannotCaptureAlly() {
        APiece[][] board = new APiece[8][8];
        Rook attacker = new Rook(Color.WHITE);
        Rook ally = new Rook(Color.WHITE);

        attacker.setPosition(new Point2D(0, 0));
        ally.setPosition(new Point2D(0, 1));

        board[0][0] = attacker;
        board[1][0] = ally;

        assertFalse(APiece.tryCapture(board, 0, 0, 0, 1));
    }

    @Test
    public void testCannotCaptureKing() {
        APiece[][] board = new APiece[8][8];
        Rook attacker = new Rook(Color.WHITE);
        APiece king = new APiece("king") {
            @Override
            public void calculateDestinations(APiece[][] board) {}
        };
        king.setColor(Color.BLACK);
        king.setPosition(new Point2D(0, 1));

        attacker.setPosition(new Point2D(0, 0));

        board[0][0] = attacker;
        board[1][0] = king;

        assertFalse(APiece.tryCapture(board, 0, 0, 0, 1));
    }
}
