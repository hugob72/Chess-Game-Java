package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.ShopController;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.article.Avatar;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour {@link ShopManager}.
 */
public class ShopManagerTest {

    private ShopManager manager;
    private GridPane grid;
    private ShopController dummyController;

    @BeforeEach
    public void setup() {
        new JFXPanel(); // initialise JavaFX Toolkit
        manager = new ShopManager();
        grid = new GridPane();
        dummyController = new ShopController(); // Ou une classe vide factice si besoin
    }

    @Test
    public void testArticleListInitialization() {
        assertFalse(manager.getArticles().isEmpty(), "La liste d’articles ne doit pas être vide après initialisation.");
        assertTrue(manager.getArticles().stream().anyMatch(a -> a instanceof Avatar), "Un avatar doit être présent.");
        assertTrue(manager.getArticles().stream().anyMatch(a -> a instanceof Template), "Un template doit être présent.");
    }

    @Test
    public void testGenerateShopGridWithAvatarFilter() {
        manager.generateShopGrid(grid, Avatar.class, dummyController);

        assertFalse(grid.getChildren().isEmpty(), "La grille ne doit pas être vide après génération.");
        for (Node node : grid.getChildren()) {
            assertTrue(node instanceof VBox, "Chaque cellule doit être un VBox.");
        }
    }

    @Test
    public void testGenerateShopGridWithPieceDesignFilter() {
        manager.generateShopGrid(grid, PieceDesign.class, dummyController);
        assertTrue(grid.getChildren().stream().allMatch(n -> n instanceof VBox), "Toutes les cellules doivent être des VBox.");
    }

    @Test
    public void testGenerateShopGridContentText() {
        manager.generateShopGrid(grid, Template.class, dummyController);

        for (Node node : grid.getChildren()) {
            VBox box = (VBox) node;
            boolean hasText = box.getChildren().stream().anyMatch(n -> n instanceof Text);
            assertTrue(hasText, "Chaque VBox doit contenir au moins un Text pour le nom ou le prix.");
        }
    }

    @Test
    public void testSelectionAfterClickSimulation() {
        // Simulation manuelle car pas de clic réel
        Article article = manager.getArticles().stream().filter(a -> a instanceof Avatar).findFirst().orElse(null);
        manager.setSelectedArticle(article);
        assertEquals(article, manager.getSelectedArticle(), "L'article sélectionné doit être mis à jour correctement.");
    }
}
