package eseo.cpoo.jfx.echecpointexe.helper;

import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe GridManager avec de vrais composants JavaFX.
 */
public class GridManagerTest {

    private GridPane chessGrid;

    @BeforeEach
    public void setUp() {
        new JFXPanel(); // Initialise JavaFX pour les tests
        chessGrid = new GridPane();
        GridManager.generateChessGrid(chessGrid, "#ffffff", "#000000");
    }

    @Test
    public void testGridSizeIsCorrect() {
        assertEquals(64, chessGrid.getChildren().size(), "La grille doit contenir 64 StackPane.");
    }

    @Test
    public void testRetrieveButtonAtPosition() {
        Button button = GridManager.getButtonAt(chessGrid, 0, 0);
        assertNotNull(button, "Le bouton à la position (0, 0) ne doit pas être null.");
    }

    @Test
    public void testRetrieveCircleAtPosition() {
        Circle circle = GridManager.getCircleAt(chessGrid, 0, 0);
        assertNotNull(circle, "Le cercle à la position (0, 0) ne doit pas être null.");
        assertFalse(circle.isVisible(), "Le cercle doit être invisible par défaut.");
    }
}
