package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.object.APiece;
import javafx.geometry.Point2D;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class BoardInitializerTest {

    private APiece[][] board;
    private AtomicInteger graphicCallCount;

    @BeforeEach
    public void setUp() {
        board = new APiece[8][8];
        graphicCallCount = new AtomicInteger(0);
    }

    @Test
    public void testPlaceAllPiecesCorrectly() {
        // Appel avec une grille nulle et un BiConsumer simulé
        GridPane dummyGrid = new GridPane(); // Ne sera pas utilisé
        BoardInitializer.placeAllPieces(board, dummyGrid, (piece, button) -> {
            // Juste pour compter les appels
            graphicCallCount.incrementAndGet();
        });

        // Vérifie qu'il y a 32 pièces placées
        int totalPieces = 0;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] != null) {
                    totalPieces++;
                    // Vérifie que la position est bien définie
                    Point2D pos = board[row][col].getPosition();
                    assertEquals(col, (int) pos.getX());
                    assertEquals(row, (int) pos.getY());
                }
            }
        }

        assertEquals(32, totalPieces, "Il doit y avoir 32 pièces initialisées");
        assertEquals(32, graphicCallCount.get(), "setPieceGraphic doit être appelé 32 fois");

        // Vérifie les couleurs aux bonnes lignes
        for (int col = 0; col < 8; col++) {
            assertEquals(Color.BLACK, board[0][col].getColor(), "La ligne 0 doit être noire");
            assertEquals(Color.BLACK, board[1][col].getColor(), "La ligne 1 doit être noire");
            assertEquals(Color.WHITE, board[6][col].getColor(), "La ligne 6 doit être blanche");
            assertEquals(Color.WHITE, board[7][col].getColor(), "La ligne 7 doit être blanche");
        }
    }
}
