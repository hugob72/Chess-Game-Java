package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.embed.swing.JFXPanel;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test pour {@link BoardInitializer}.
 */
public class BoardInitializerTest {

    private APiece[][] board;
    private GridPane grid;

    @BeforeEach
    public void setup() {
        // 🔧 Initialise JavaFX Toolkit avant tout composant
        new JFXPanel();

        board = new APiece[8][8];
        grid = new GridPane();
        GridManager.generateChessGrid(grid, "#FFFFFF", "#000000");
    }

    @Test
    public void testInitialPlacement() {
        BoardInitializer.placeAllPiecesInitialisation(board, grid, (piece, btn) -> {
            // On ignore l'UI ici
        });

        assertNotNull(board[0][4], "Roi noir manquant");
        assertNotNull(board[7][4], "Roi blanc manquant");
        assertEquals("king", board[0][4].getType());
        assertEquals(Color.BLACK, board[0][4].getColor());
        assertEquals(Color.WHITE, board[7][4].getColor());
    }

    @Test
    public void testPlaceAllPieces_NoException() {
        assertDoesNotThrow(() ->
                BoardInitializer.placeAllPieces(board, grid, (piece, btn) -> {
                    // Pas de logique graphique ici
                })
        );
    }
}
