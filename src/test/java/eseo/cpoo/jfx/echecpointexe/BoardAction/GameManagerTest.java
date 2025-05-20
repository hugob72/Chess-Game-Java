package eseo.cpoo.jfx.echecpointexe.BoardAction;

import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe GameManager.
 */
public class GameManagerTest {

    private GameManager manager;

    @BeforeEach
    public void setup() {
        manager = new GameManager();
    }

    @Test
    public void testDefaultCurrentPlayerIsPlayerOne() {
        assertEquals(manager.getPlayerOne(), manager.getCurrentPlayer(), "Le joueur courant doit être le joueur un par défaut.");
    }

    @Test
    public void testNextTurnChangesCurrentPlayer() {
        Player current = manager.getCurrentPlayer();
        manager.nextTurn();
        assertNotEquals(current, manager.getCurrentPlayer(), "Le joueur courant doit changer après un tour.");
    }

    @Test
    public void testSelectedPieceDesignNotNull() {
        assertNotNull(manager.getSelectedPieceDesign(), "Le design des pièces doit être initialisé.");
    }

    @Test
    public void testSelectedTemplateNotNull() {
        assertNotNull(manager.getSelectedTemplate(), "Le template doit être initialisé.");
    }

    @Test
    public void testSetPlayerInCheck() {
        manager.setPlayerInCheck(manager.getPlayerOne(), true);
        assertTrue(manager.isPlayerInCheck(manager.getPlayerOne()), "Le joueur un devrait être en échec.");
    }

    @Test
    public void testResetGameManager() {
        manager.setPlayerInCheck(manager.getPlayerOne(), true);
        manager.setPlayerInCheck(manager.getPlayerTwo(), true);
        manager.nextTurn();
        manager.reset();

        assertEquals(manager.getPlayerOne(), manager.getCurrentPlayer(), "Après un reset, le joueur courant doit être joueur un.");
        assertFalse(manager.isPlayerInCheck(manager.getPlayerOne()), "Le joueur un ne doit pas être en échec après un reset.");
        assertFalse(manager.isPlayerInCheck(manager.getPlayerTwo()), "Le joueur deux ne doit pas être en échec après un reset.");
    }

    @Test
    public void testInitialiseAddsPiecesToPlayers() {
        manager.initialise();
        assertEquals(16, manager.getPlayerOne().getPieces().size(), "Le joueur un doit avoir 16 pièces après initialisation.");
        assertEquals(16, manager.getPlayerTwo().getPieces().size(), "Le joueur deux doit avoir 16 pièces après initialisation.");
    }
}
