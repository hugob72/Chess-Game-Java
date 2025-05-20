package eseo.cpoo.jfx.echecpointexe.factory;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.pieces.*;
import javafx.scene.paint.Color;

/**
 * Classe utilitaire de fabrication de pièces d'échecs.
 * <p>
 * Fournit des méthodes statiques permettant :
 * <ul>
 *     <li>La création dynamique d'une pièce à partir de son type</li>
 *     <li>La mise à jour des chemins de rendu (URL) des pièces</li>
 * </ul>
 * Cette classe est non instanciable (constructeur privé).
 * </p>
 *
 * @author ChatGPT
 */
public final class PieceFactory {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe utilitaire.
     */
    private PieceFactory() {
        // Empêche l’instanciation
    }

    /**
     * Crée dynamiquement une instance de pièce d’échecs à partir de son type et de sa couleur.
     *
     * @param type  Le nom de la pièce à créer (ex: "Rook", "Pawn", "Queen", etc.)
     * @param color La couleur de la pièce (Color.BLACK ou Color.WHITE)
     * @return Une instance de {@link APiece} correspondant au type et à la couleur spécifiée
     * @throws IllegalArgumentException si le type fourni n'est pas reconnu
     */
    public static APiece create(String type, Color color, int x, int y) {
        return switch (type) {
            case "Rook" -> new Rook(color, x, y);
            case "Knight" -> new Knight(color, x, y);
            case "Bishop" -> new Bishop(color, x, y);
            case "Queen" -> new Queen(color, x, y);
            case "King" -> new King(color, x, y);
            case "Pawn" -> new Pawn(color, x, y);
            default -> throw new IllegalArgumentException("Type de pièce inconnu : " + type);
        };
    }

    /**
     * Met à jour le chemin d'affichage (URL de rendu) de toutes les pièces présentes sur un plateau.
     * <p>
     * Le nom du fichier est construit automatiquement selon la convention :
     * {@code url + type + "_" + couleur + ".png"}
     * </p>
     *
     * @param pieces Tableau 2D représentant le plateau avec les pièces
     * @param url    Chemin de base vers les images de rendu
     */
    public static void changePiecesRenderUrl(APiece[][] pieces, String url) {
        for (int row = 0; row < pieces.length; row++) {
            for (int col = 0; col < pieces[row].length; col++) {
                APiece piece = pieces[row][col];
                if (piece != null) {
                    String colorName = (Color.BLACK.equals(piece.getColor())) ? "black" : "white";
                    piece.setRenderUrl(url + piece.getType() + "_" + colorName + ".png");
                }
            }
        }
    }

}
