package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.util.function.BiConsumer;

/**
 * Utility class for initializing the chessboard with all the starting pieces.
 */
public final class BoardInitializer {

    private BoardInitializer() {
        // Utility class should not be instantiated
    }

    /**
     * Places all initial pieces (back rows and pawns) on the chessboard.
     *
     * @param board the logical 2D array representing the board
     * @param chessGrid the JavaFX GridPane used to display the board
     * @param setPieceGraphic method reference to apply piece graphics to UI buttons
     * @param playerOne first player
     * @param playerTwo second player
     */
    public static void placeAllPiecesInitialisation(APiece[][] board, GridPane chessGrid,
                                                    BiConsumer<APiece, Button> setPieceGraphic, Player playerOne, Player playerTwo) {
        // Placement des pièces du joueur 1
        for (APiece piece : playerOne.getPieces()) {
            board[piece.getY()][piece.getX()] = piece;
            Button btn = GridManager.getButtonAt(chessGrid, piece.getX(), piece.getY());
            setPieceGraphic.accept(piece, btn);
        }

        // Placement des pièces du joueur 2
        for (APiece piece : playerTwo.getPieces()) {
            board[piece.getY()][piece.getX()] = piece;
            Button btn = GridManager.getButtonAt(chessGrid, piece.getX(), piece.getY());
            setPieceGraphic.accept(piece, btn);
        }
    }

    public static void placeAllPieces(APiece[][] board, GridPane chessGrid,
                                                    BiConsumer<APiece, Button> setPieceGraphic) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                APiece piece = board[row][col];
                if (piece != null) {
                    Button btn = GridManager.getButtonAt(chessGrid, col, row);
                    setPieceGraphic.accept(board[row][col], btn);
                }
            }
        }
    }
}
