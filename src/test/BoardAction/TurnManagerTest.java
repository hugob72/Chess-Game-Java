package BoardAction;

import eseo.cpoo.jfx.echecpointexe.BoardAction.TurnManager;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TurnManagerTest {

    private TurnManager turnManager;

    @BeforeEach
    void setUp() {
        turnManager = new TurnManager();
    }

    @Test
    void testInitialCurrentPlayerIsWhite() {
        assertEquals(Color.WHITE, turnManager.getCurrentPlayer(), "Le premier joueur doit être Blanc.");
    }

    @Test
    void testNextTurnSwitchesPlayer() {
        turnManager.nextTurn();
        assertEquals(Color.BLACK, turnManager.getCurrentPlayer(), "Après un tour, ce doit être au joueur Noir.");

        turnManager.nextTurn();
        assertEquals(Color.WHITE, turnManager.getCurrentPlayer(), "Après deux tours, retour au joueur Blanc.");
    }

    @Test
    void testGetNextPlayer() {
        assertEquals(Color.BLACK, turnManager.getNextPlayer(), "Après Blanc, le prochain est Noir.");

        turnManager.nextTurn();
        assertEquals(Color.WHITE, turnManager.getNextPlayer(), "Après Noir, le prochain est Blanc.");
    }

    @Test
    void testSetAndCheckPlayerInCheck() {
        // Aucun joueur ne doit être en échec au début
        assertFalse(turnManager.isPlayerInCheck(Color.WHITE));
        assertFalse(turnManager.isPlayerInCheck(Color.BLACK));

        turnManager.setPlayerInCheck(Color.WHITE, true);
        assertTrue(turnManager.isPlayerInCheck(Color.WHITE));
        assertFalse(turnManager.isPlayerInCheck(Color.BLACK));

        turnManager.setPlayerInCheck(Color.BLACK, true);
        assertTrue(turnManager.isPlayerInCheck(Color.BLACK));
    }

    @Test
    void testIsCurrentPlayerInCheck() {
        assertFalse(turnManager.isCurrentPlayerInCheck(), "Blanc ne devrait pas être en échec au début.");

        turnManager.setPlayerInCheck(Color.WHITE, true);
        assertTrue(turnManager.isCurrentPlayerInCheck(), "Blanc est mis en échec.");

        turnManager.nextTurn(); // Passe au noir
        assertFalse(turnManager.isCurrentPlayerInCheck(), "Noir n'est pas encore en échec.");

        turnManager.setPlayerInCheck(Color.BLACK, true);
        assertTrue(turnManager.isCurrentPlayerInCheck(), "Noir est mis en échec.");
    }

    @Test
    void testResetResetsEverything() {
        turnManager.setPlayerInCheck(Color.WHITE, true);
        turnManager.setPlayerInCheck(Color.BLACK, true);
        turnManager.nextTurn(); // Noir joue

        turnManager.reset();

        assertEquals(Color.WHITE, turnManager.getCurrentPlayer(), "Après reset, Blanc doit rejouer.");
        assertFalse(turnManager.isPlayerInCheck(Color.WHITE), "Après reset, Blanc ne doit pas être en échec.");
        assertFalse(turnManager.isPlayerInCheck(Color.BLACK), "Après reset, Noir ne doit pas être en échec.");
    }
}
