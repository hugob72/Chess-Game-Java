package eseo.cpoo.jfx.echecpointexe.model.player;

import eseo.cpoo.jfx.echecpointexe.model.APiece;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.model.pieces.King;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("TestPlayer");
    }

    @Test
    void testInitialValues() {
        assertEquals("TestPlayer", player.getNickname());
        assertEquals(0, player.getElo());
        assertEquals(League.BRONZE, player.getLeague());
        assertEquals(0, player.getCoins());
        assertTrue(player.getArticles().isEmpty());
        assertTrue(player.getPieces().isEmpty());
        assertFalse(player.isInCheck());
    }

    @Test
    void testSetters() {
        player.setNickname("NewName");
        player.setElo(1200);
        player.setLeague(League.GOLD);
        player.setCoins(500);

        assertEquals("NewName", player.getNickname());
        assertEquals(1200, player.getElo());
        assertEquals(League.GOLD, player.getLeague());
        assertEquals(500, player.getCoins());
    }

    @Test
    void testAddAndGetArticles() {
        Template article = new Template("TestTemplate", 100, "blue", "green");
        player.addArticle(article);

        assertEquals(1, player.getArticles().size());
        assertEquals("TestTemplate", player.getArticles().get(0).getName());
    }

    @Test
    void testAddAndGetPieces() {
        APiece king = new King(Color.BLACK, 4, 0);
        player.addPieces(king);

        assertEquals(1, player.getPieces().size());
        assertEquals(king, player.getPieces().get(0));
    }

    @Test
    void testInCheckFlag() {
        assertFalse(player.isInCheck());

        player.setInCheck(true);
        assertTrue(player.isInCheck());
    }

    @Test
    void testFindKing() {
        APiece king = new King(Color.WHITE, 4, 7);
        player.addPieces(king);
        player.addPieces(new King(Color.BLACK, 4, 0)); // Add a second for safety

        King foundKing = player.findKing();
        assertNotNull(foundKing);
        assertEquals(Color.WHITE, foundKing.getColor());
        assertEquals(4, foundKing.getX());
        assertEquals(7, foundKing.getY());
    }

    @Test
    void testFindKingReturnsNullIfNotPresent() {
        assertNull(player.findKing());
    }
}
