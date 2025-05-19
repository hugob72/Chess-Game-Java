package eseo.cpoo.jfx.echecpointexe.model.article;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Template.
 */
public class TemplateTest {

    @Test
    public void testTemplateAttributes() {
        Template template = new Template("Forest Calm", 850, "green", "darkgreen");

        assertEquals("Forest Calm", template.getName());
        assertEquals(850, template.getPrice());
        assertEquals("green", template.getFirstColor());
        assertEquals("darkgreen", template.getSecondColor());
    }

    @Test
    public void testTemplateSetters() {
        Template template = new Template("Forest Calm", 850, "green", "darkgreen");

        template.setName("Ocean Breeze");
        template.setPrice(1200);
        template.setFirstColor("blue");
        template.setSecondColor("lightblue");

        assertEquals("Ocean Breeze", template.getName());
        assertEquals(1200, template.getPrice());
        assertEquals("blue", template.getFirstColor());
        assertEquals("lightblue", template.getSecondColor());
    }
}
