package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.factory.PieceFactory;
import eseo.cpoo.jfx.echecpointexe.model.APiece;
import javafx.geometry.Point2D;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.util.function.BiConsumer;

/**
 * Classe utilitaire pour l'initialisation du plateau d'échecs.
 * Elle permet de placer toutes les pièces dans leur position initiale.
 */
public final class BoardInitializer {

    /**
     * Constructeur privé pour empêcher l’instanciation.
     */
    private BoardInitializer() {
        // Utility class should not be instantiated
    }

    /**
     * Place toutes les pièces de départ (lignes arrière et pions) sur le plateau.
     *
     * @param board tableau logique représentant l’état des pièces
     * @param chessGrid grille JavaFX représentant l’échiquier
     * @param setPieceGraphic méthode pour afficher les pièces sur les boutons
     */
    public static void placeAllPiecesInitialisation(APiece[][] board, GridPane chessGrid,
                                                    BiConsumer<APiece, Button> setPieceGraphic) {
        placeBackRow(board, 0, true, chessGrid, setPieceGraphic);   // Noirs
        placePawns(board, 1, true, chessGrid, setPieceGraphic);     // Noirs
        placeBackRow(board, 7, false, chessGrid, setPieceGraphic);  // Blancs
        placePawns(board, 6, false, chessGrid, setPieceGraphic);    // Blancs
    }

    /**
     * Place toutes les pièces déjà présentes dans le tableau sur l’interface graphique.
     *
     * @param board tableau logique des pièces
     * @param chessGrid grille JavaFX représentant l’échiquier
     * @param setPieceGraphic méthode de mise à jour graphique
     */
    public static void placeAllPieces(APiece[][] board, GridPane chessGrid,
                                      BiConsumer<APiece, Button> setPieceGraphic) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                APiece piece = board[row][col];
                if (piece != null) {
                    Button btn = GridManager.getButtonAt(chessGrid, col, row);
                    setPieceGraphic.accept(piece, btn);
                }
            }
        }
    }

    /**
     * Place les pièces majeures (hors pions) pour une couleur donnée.
     *
     * @param board tableau logique du plateau
     * @param row ligne sur laquelle placer les pièces
     * @param isBlack true si pièces noires, false si blanches
     * @param chessGrid grille graphique de l’échiquier
     * @param setPieceGraphic méthode pour dessiner les pièces
     */
    private static void placeBackRow(APiece[][] board, int row, boolean isBlack,
                                     GridPane chessGrid,
                                     BiConsumer<APiece, Button> setPieceGraphic) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        String[] types = {"Rook", "Knight", "Bishop", "Queen", "King", "Bishop", "Knight", "Rook"};

        for (int col = 0; col < 8; col++) {
            APiece piece = PieceFactory.create(types[col], color);
            piece.setPosition(new Point2D(col, row));
            board[row][col] = piece;
            Button btn = GridManager.getButtonAt(chessGrid, col, row);
            setPieceGraphic.accept(piece, btn);
        }
    }

    /**
     * Place les pions pour une couleur donnée.
     *
     * @param board tableau logique du plateau
     * @param row ligne à remplir
     * @param isBlack true si pions noirs, false si blancs
     * @param chessGrid grille graphique
     * @param setPieceGraphic méthode de rendu graphique
     */
    private static void placePawns(APiece[][] board, int row, boolean isBlack,
                                   GridPane chessGrid,
                                   BiConsumer<APiece, Button> setPieceGraphic) {
        Color color = isBlack ? Color.BLACK : Color.WHITE;
        for (int col = 0; col < 8; col++) {
            APiece pawn = PieceFactory.create("Pawn", color);
            pawn.setPosition(new Point2D(col, row));
            board[row][col] = pawn;
            Button btn = GridManager.getButtonAt(chessGrid, col, row);
            setPieceGraphic.accept(pawn, btn);
        }
    }
}
