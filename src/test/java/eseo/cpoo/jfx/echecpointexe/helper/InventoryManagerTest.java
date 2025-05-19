package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.InventoryController;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour InventoryManager utilisant uniquement JavaFX.
 */
public class InventoryManagerTest {

    private GridPane inventoryGrid;
    private InventoryManager manager;

    @BeforeEach
    public void setUp() {
        new JFXPanel(); // Initialise JavaFX pour les tests

        inventoryGrid = new GridPane();
        manager = new InventoryManager();

        // Création d’un joueur vide
        Player fakePlayer = new Player("Test");
        fakePlayer.setArticles(Collections.emptyList());

        // Contrôleur bidon sans interaction
        InventoryController fakeController = new InventoryController();

        manager.generateInventoryGrid(inventoryGrid, fakePlayer, fakeController);
    }

    @Test
    public void testEmptyInventoryGrid() {
        assertEquals(0, inventoryGrid.getChildren().size(), "La grille doit être vide pour un joueur sans articles.");
    }

    @Test
    public void testManualVBoxInsertion() {
        VBox vbox = new VBox(new Button("Test"), new Text("Demo"));
        inventoryGrid.add(vbox, 0, 0);

        Node node = inventoryGrid.getChildren().get(0);
        assertTrue(node instanceof VBox, "L’élément ajouté doit être un VBox.");
    }
}
