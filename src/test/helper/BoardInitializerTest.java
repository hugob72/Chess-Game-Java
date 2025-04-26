package helper;

import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;
import eseo.cpoo.jfx.echecpointexe.helper.BoardInitializer;
import eseo.cpoo.jfx.echecpointexe.object.APiece;
import eseo.cpoo.jfx.echecpointexe.util.MockGridPane;
import javafx.geometry.Point2D;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class BoardInitializerTest {

    private APiece[][] board;
    private MockGridPane mockGrid;
    private AtomicInteger graphicCallCount;

    @BeforeEach
    void setUp() {
        board = new APiece[8][8];
        mockGrid = new MockGridPane();
        graphicCallCount = new AtomicInteger(0);

        for (int col = 0; col < 8; col++) {
            for (int row = 0; row < 8; row++) {
                mockGrid.addButton(col, row);
            }
        }
    }

    @Test
    void testPlaceAllPiecesWithMockGrid() {
        placeAllPiecesMock(board, mockGrid);

        for (int col = 0; col < 8; col++) {
            assertNotNull(board[1][col]);
            assertNotNull(board[6][col]);
            assertEquals(Color.WHITE, board[1][col].getColor());
            assertEquals(Color.WHITE, board[6][col].getColor());
        }

        for (int col = 0; col < 8; col++) {
            assertNotNull(mockGrid.getButtonAt(col, 1).getPiece());
            assertNotNull(mockGrid.getButtonAt(col, 6).getPiece());
        }
    }

    @Test
    void testPlaceAllPiecesCorrectlyWithRealBoardInitializer() {
        // Appel réel de BoardInitializer avec un GridPane bidon
        GridPane dummyGrid = new GridPane();
        BoardInitializer.placeAllPieces(board, dummyGrid, (piece, button) -> {
            graphicCallCount.incrementAndGet(); // Simule l'application graphique
        });

        int totalPieces = 0;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] != null) {
                    totalPieces++;
                    Point2D pos = board[row][col].getPosition();
                    assertEquals(col, (int) pos.getX());
                    assertEquals(row, (int) pos.getY());
                }
            }
        }

        assertEquals(32, totalPieces, "Il doit y avoir 32 pièces initialisées");
        assertEquals(32, graphicCallCount.get(), "La méthode setPieceGraphic doit être appelée 32 fois");

        for (int col = 0; col < 8; col++) {
            assertEquals(Color.BLACK, board[0][col].getColor(), "Ligne 0 doit être noire");
            assertEquals(Color.BLACK, board[1][col].getColor(), "Ligne 1 doit être noire");
            assertEquals(Color.WHITE, board[6][col].getColor(), "Ligne 6 doit être blanche");
            assertEquals(Color.WHITE, board[7][col].getColor(), "Ligne 7 doit être blanche");
        }
    }

    // Version de simulation sans GridPane réel
    private void placeAllPiecesMock(APiece[][] board, MockGridPane mockGrid) {
        for (int col = 0; col < 8; col++) {
            // Pions blancs ligne 1
            APiece pawn1 = PieceFactory.create("Pawn", Color.WHITE);
            pawn1.setPosition(new Point2D(col, 1));
            board[1][col] = pawn1;
            mockGrid.getButtonAt(col, 1).setPiece(pawn1);

            // Pions blancs ligne 6
            APiece pawn2 = PieceFactory.create("Pawn", Color.WHITE);
            pawn2.setPosition(new Point2D(col, 6));
            board[6][col] = pawn2;
            mockGrid.getButtonAt(col, 6).setPiece(pawn2);
        }
    }
}
