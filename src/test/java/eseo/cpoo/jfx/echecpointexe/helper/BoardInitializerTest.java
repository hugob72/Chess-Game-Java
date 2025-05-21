package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.pieces.Pawn;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.BiConsumer;

import static org.junit.jupiter.api.Assertions.*;

public class BoardInitializerTest {

    private APiece[][] board;
    private GridPane grid;
    private Player playerOne;
    private Player playerTwo;

    @BeforeEach
    public void setup() {
        // Initialise JavaFX runtime
        new JFXPanel();

        board = new APiece[8][8];
        grid = new GridPane();
        GridManager.generateChessGrid(grid, "#FFFFFF", "#000000");

        playerOne = new Player("White");
        playerTwo = new Player("Black");

        // Ajouter une pièce de test à chaque joueur
        playerOne.addPieces(new Pawn(Color.WHITE, 0, 6));
        playerTwo.addPieces(new Pawn(Color.BLACK, 0, 1));
    }

    @Test
    public void testPlaceAllPiecesInitialisation() {
        BoardInitializer.placeAllPiecesInitialisation(board, grid, (piece, btn) -> {
            btn.setText(piece.getType().substring(0, 1)); // simple assignation visuelle
        }, playerOne, playerTwo);

        assertNotNull(board[6][0], "La pièce blanche doit être placée à (0,6)");
        assertNotNull(board[1][0], "La pièce noire doit être placée à (0,1)");

        Button whiteBtn = GridManager.getButtonAt(grid, 0, 6);
        Button blackBtn = GridManager.getButtonAt(grid, 0, 1);
        assertEquals("p", whiteBtn.getText());
        assertEquals("p", blackBtn.getText());
    }

    @Test
    public void testPlaceAllPiecesFromBoard() {
        board[6][0] = new Pawn(Color.WHITE, 0, 6);
        board[1][0] = new Pawn(Color.BLACK, 0, 1);

        BoardInitializer.placeAllPieces(board, grid, (piece, btn) -> {
            btn.setText(piece.getType().substring(0, 1));
        });

        Button whiteBtn = GridManager.getButtonAt(grid, 0, 6);
        Button blackBtn = GridManager.getButtonAt(grid, 0, 1);
        assertEquals("p", whiteBtn.getText());
        assertEquals("p", blackBtn.getText());
    }
}
