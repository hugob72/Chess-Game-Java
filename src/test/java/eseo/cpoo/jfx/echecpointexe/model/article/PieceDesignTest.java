package eseo.cpoo.jfx.echecpointexe.model.article;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test unitaire de la classe {@link PieceDesign}.
 */
public class PieceDesignTest {

    @Test
    public void testConstructorAndGetters() {
        PieceDesign design = new PieceDesign("Classic Set", 500, "/assets/pieces/classic");

        assertEquals("Classic Set", design.getName());
        assertEquals(500, design.getPrice());
        assertEquals("/assets/pieces/classic", design.getPathResource());
    }

    @Test
    public void testSetters() {
        PieceDesign design = new PieceDesign("Set A", 300, "/old/path");
        design.setName("Set B");
        design.setPrice(600);
        design.setPathResource("/new/path");

        assertEquals("Set B", design.getName());
        assertEquals(600, design.getPrice());
        assertEquals("/new/path", design.getPathResource());
    }
}
