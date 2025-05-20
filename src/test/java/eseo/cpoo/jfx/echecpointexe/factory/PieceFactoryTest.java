package eseo.cpoo.jfx.echecpointexe.factory;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.pieces.*;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test pour {@link PieceFactory}.
 */
public class PieceFactoryTest {

    @Test
    public void testCreateValidPieces() {
        APiece rook = PieceFactory.create("Rook", Color.WHITE, 0, 0);
        assertTrue(rook instanceof Rook);
        assertEquals(Color.WHITE, rook.getColor());

        APiece knight = PieceFactory.create("Knight", Color.BLACK, 1, 0);
        assertTrue(knight instanceof Knight);
        assertEquals(Color.BLACK, knight.getColor());

        APiece bishop = PieceFactory.create("Bishop", Color.WHITE, 2, 0);
        assertTrue(bishop instanceof Bishop);

        APiece queen = PieceFactory.create("Queen", Color.BLACK, 3, 0);
        assertTrue(queen instanceof Queen);

        APiece king = PieceFactory.create("King", Color.WHITE, 4, 0);
        assertTrue(king instanceof King);

        APiece pawn = PieceFactory.create("Pawn", Color.BLACK, 5, 0);
        assertTrue(pawn instanceof Pawn);
    }

    @Test
    public void testCreateInvalidTypeThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            PieceFactory.create("Dragon", Color.WHITE, 0, 0);
        });

        assertEquals("Type de pièce inconnu : Dragon", exception.getMessage());
    }

    @Test
    public void testChangePiecesRenderUrl() {
        APiece[][] board = new APiece[8][8];
        board[0][0] = new Rook(Color.BLACK, 0, 0);
        board[0][1] = new Queen(Color.WHITE, 1, 0);
        board[1][0] = new Pawn(Color.BLACK, 0, 1);

        PieceFactory.changePiecesRenderUrl(board, "/path/to/img/");

        assertEquals("/path/to/img/rook_black.png", board[0][0].getRenderUrl());
        assertEquals("/path/to/img/queen_white.png", board[0][1].getRenderUrl());
        assertEquals("/path/to/img/pawn_black.png", board[1][0].getRenderUrl());
    }
}
