package eseo.cpoo.jfx.echecpointexe.BoardAction;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test unitaire pour {@link TurnManager}.
 * Vérifie le comportement du changement de tour, la gestion du plateau,
 * des joueurs, des thèmes et de l’état d’échec.
 *
 * @author ChatGPT
 */
public class TurnManagerTest {

    private TurnManager turnManager;

    /**
     * Initialise une instance propre de TurnManager avant chaque test.
     */
    @BeforeEach
    public void setUp() {
        turnManager = new TurnManager();
    }

    /**
     * Teste l’alternance entre joueurs (blanc/noir).
     */
    @Test
    public void testNextTurnSwitchesPlayer() {
        assertEquals(Color.WHITE, turnManager.getCurrentPlayer());
        turnManager.nextTurn();
        assertEquals(Color.BLACK, turnManager.getCurrentPlayer());
        turnManager.nextTurn();
        assertEquals(Color.WHITE, turnManager.getCurrentPlayer());
    }

    /**
     * Teste si l’état d’échec pour un joueur est bien géré.
     */
    @Test
    public void testSetAndGetPlayerInCheck() {
        turnManager.setPlayerInCheck(Color.WHITE, true);
        turnManager.setPlayerInCheck(Color.BLACK, false);

        assertTrue(turnManager.isPlayerInCheck(Color.WHITE));
        assertFalse(turnManager.isPlayerInCheck(Color.BLACK));
    }

    /**
     * Vérifie la réinitialisation complète du manager.
     */
    @Test
    public void testReset() {
        turnManager.setPlayerInCheck(Color.WHITE, true);
        turnManager.setPlayerInCheck(Color.BLACK, true);
        turnManager.nextTurn();

        turnManager.reset();

        assertEquals(Color.WHITE, turnManager.getCurrentPlayer());
        assertFalse(turnManager.isPlayerInCheck(Color.WHITE));
        assertFalse(turnManager.isPlayerInCheck(Color.BLACK));
    }

    /**
     * Vérifie que le plateau est bien initialisé.
     */
    @Test
    public void testBoardInitialization() {
        APiece[][] board = turnManager.getBoard();
        assertNotNull(board);
        assertEquals(8, board.length);
        assertEquals(8, board[0].length);
    }

    /**
     * Vérifie l’accès à la liste des pièces.
     */
    @Test
    public void testAPieceListAccess() {
        List<APiece> pieces = turnManager.getAPieceList();
        assertNotNull(pieces);
        assertTrue(pieces.isEmpty());
    }

    /**
     * Vérifie que les thèmes par défaut sont bien définis.
     */
    @Test
    public void testDefaultTemplateAndDesign() {
        PieceDesign design = turnManager.getSelectedPieceDesign();
        Template template = turnManager.getSelectedTemplate();

        assertNotNull(design);
        assertNotNull(template);

        assertEquals("Default", design.getName());
        assertEquals("Template1", template.getName());
    }

    /**
     * Vérifie la méthode getNextPlayer().
     */
    @Test
    public void testGetNextPlayer() {
        assertEquals(Color.BLACK, turnManager.getNextPlayer());
        turnManager.nextTurn();
        assertEquals(Color.WHITE, turnManager.getNextPlayer());
    }
}
