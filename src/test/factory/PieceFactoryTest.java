package factory;

import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;
import eseo.cpoo.jfx.echecpointexe.object.APiece;
import eseo.cpoo.jfx.echecpointexe.object.Pieces.*;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PieceFactoryTest {

    @Test
    public void testCreateRook() {
        APiece rook = PieceFactory.create("Rook", Color.WHITE);
        assertNotNull(rook);
        assertTrue(rook instanceof Rook);
        assertEquals(Color.WHITE, rook.getColor());
    }

    @Test
    public void testCreateKnight() {
        APiece knight = PieceFactory.create("Knight", Color.BLACK);
        assertNotNull(knight);
        assertTrue(knight instanceof Knight);
        assertEquals(Color.BLACK, knight.getColor());
    }

    @Test
    public void testCreateBishop() {
        APiece bishop = PieceFactory.create("Bishop", Color.WHITE);
        assertNotNull(bishop);
        assertTrue(bishop instanceof Bishop);
        assertEquals(Color.WHITE, bishop.getColor());
    }

    @Test
    public void testCreateQueen() {
        APiece queen = PieceFactory.create("Queen", Color.BLACK);
        assertNotNull(queen);
        assertTrue(queen instanceof Queen);
        assertEquals(Color.BLACK, queen.getColor());
    }

    @Test
    public void testCreateKing() {
        APiece king = PieceFactory.create("King", Color.WHITE);
        assertNotNull(king);
        assertTrue(king instanceof King);
        assertEquals(Color.WHITE, king.getColor());
    }

    @Test
    public void testCreatePawn() {
        APiece pawn = PieceFactory.create("Pawn", Color.BLACK);
        assertNotNull(pawn);
        assertTrue(pawn instanceof Pawn);
        assertEquals(Color.BLACK, pawn.getColor());
    }

    @Test
    public void testCreateInvalidTypeThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            PieceFactory.create("Dragon", Color.WHITE);
        });
        assertTrue(exception.getMessage().contains("Type de pièce inconnu"));
    }
}