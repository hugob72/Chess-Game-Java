package eseo.cpoo.jfx.echecpointexe.factory;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.pieces.*;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test pour {@link PieceFactory}.
 * Vérifie la création dynamique des pièces et la mise à jour des URLs de rendu.
 *
 * @author ChatGPT
 */
public class PieceFactoryTest {

    /**
     * Vérifie que chaque type de pièce est correctement instancié.
     */
    @Test
    public void testCreateValidPieceTypes() {
        APiece rook = PieceFactory.create("Rook", Color.WHITE);
        assertTrue(rook instanceof Rook);

        APiece knight = PieceFactory.create("Knight", Color.BLACK);
        assertTrue(knight instanceof Knight);

        APiece bishop = PieceFactory.create("Bishop", Color.WHITE);
        assertTrue(bishop instanceof Bishop);

        APiece queen = PieceFactory.create("Queen", Color.BLACK);
        assertTrue(queen instanceof Queen);

        APiece king = PieceFactory.create("King", Color.WHITE);
        assertTrue(king instanceof King);

        APiece pawn = PieceFactory.create("Pawn", Color.BLACK);
        assertTrue(pawn instanceof Pawn);
    }

    /**
     * Vérifie que la création d'un type inconnu déclenche une exception.
     */
    @Test
    public void testCreateInvalidPieceTypeThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            PieceFactory.create("Dragon", Color.WHITE);
        });

        assertTrue(exception.getMessage().contains("Type de pièce inconnu"));
    }

    /**
     * Vérifie que les URLs de rendu sont correctement mises à jour pour chaque pièce du plateau.
     */
    @Test
    public void testChangePiecesRenderUrl() {
        APiece[][] board = new APiece[8][8];
        board[0][0] = new Rook(Color.BLACK);
        board[0][1] = new Knight(Color.WHITE);

        String newBaseUrl = "/nouveau/chemin/";
        PieceFactory.changePiecesRenderUrl(board, newBaseUrl);

        assertEquals("/nouveau/chemin/rook_black.png", board[0][0].getRenderUrl());
        assertEquals("/nouveau/chemin/knight_white.png", board[0][1].getRenderUrl());
    }

}
