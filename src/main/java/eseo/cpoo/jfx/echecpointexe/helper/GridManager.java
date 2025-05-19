package eseo.cpoo.jfx.echecpointexe.helper;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;

/**
 * Classe utilitaire pour gérer la génération de la grille d’échiquier
 * et l’accès aux composants graphiques à des coordonnées spécifiques.
 */
public final class GridManager {

    private static ComponentFactory factory = new ComponentFactory();

    /**
     * Constructeur privé pour empêcher l’instanciation.
     */
    private GridManager() {
        // Utility class, no instantiation
    }

    /**
     * Définit une fabrique personnalisée pour la création des composants JavaFX.
     * Utile pour injecter des mocks en test.
     *
     * @param f la fabrique de composants à utiliser
     */
    public static void setComponentFactory(ComponentFactory f) {
        factory = f;
    }

    /**
     * Génère une grille d’échecs 8x8 avec couleurs alternées et ajoute un bouton et un cercle par case.
     *
     * @param chessGrid   le conteneur GridPane dans lequel insérer les cases
     * @param firstColor  la couleur du premier type de case (ex: claire)
     * @param secondColor la couleur du second type de case (ex: foncée)
     */
    public static void generateChessGrid(GridPane chessGrid, String firstColor, String secondColor) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                StackPane stackPane = new StackPane();

                Button square = factory.createButton();
                square.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                square.setStyle((row + col) % 2 == 0
                        ? "-fx-background-color: " + firstColor + ";"
                        : "-fx-background-color: " + secondColor + ";");

                Circle circle = factory.createCircle();
                circle.getStyleClass().add("dark-orange");
                circle.setMouseTransparent(true);
                circle.setVisible(false);

                stackPane.getChildren().addAll(square, circle);

                GridPane.setHgrow(stackPane, Priority.ALWAYS);
                GridPane.setVgrow(stackPane, Priority.ALWAYS);

                chessGrid.add(stackPane, col, row);
            }
        }
    }

    /**
     * Récupère le bouton situé à une position spécifique dans la grille.
     *
     * @param chessGrid le GridPane contenant les boutons
     * @param col       la colonne ciblée
     * @param row       la ligne ciblée
     * @return le bouton à la position donnée, ou null si non trouvé
     */
    public static Button getButtonAt(GridPane chessGrid, int col, int row) {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof StackPane stackPane) {
                for (Node child : stackPane.getChildren()) {
                    if (child instanceof Button btn) {
                        Integer c = GridPane.getColumnIndex(node);
                        Integer r = GridPane.getRowIndex(node);
                        if ((c == null ? 0 : c) == col && (r == null ? 0 : r) == row) {
                            return btn;
                        }
                    }
                }
            }
        }
        return null;
    }

    /**
     * Récupère le cercle (utilisé pour indiquer une destination possible) à une position donnée.
     *
     * @param chessGrid la grille contenant les cercles
     * @param col       la colonne ciblée
     * @param row       la ligne ciblée
     * @return le cercle à la position demandée, ou null si aucun trouvé
     */
    public static Circle getCircleAt(GridPane chessGrid, int col, int row) {
        for (Node node : chessGrid.getChildren()) {
            if (node instanceof StackPane stackPane) {
                for (Node child : stackPane.getChildren()) {
                    if (child instanceof Circle circle) {
                        Integer c = GridPane.getColumnIndex(node);
                        Integer r = GridPane.getRowIndex(node);
                        if ((c == null ? 0 : c) == col && (r == null ? 0 : r) == row) {
                            return circle;
                        }
                    }
                }
            }
        }
        return null;
    }
}
