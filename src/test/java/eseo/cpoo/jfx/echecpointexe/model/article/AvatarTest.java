package eseo.cpoo.jfx.echecpointexe.model.article;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Avatar.
 */
public class AvatarTest {

    private static class ConcreteAvatar extends Avatar {
        public ConcreteAvatar(String name, int price, String pathResource) {
            super(name, price, pathResource);
        }
    }

    @Test
    public void testAvatarAttributes() {
        ConcreteAvatar avatar = new ConcreteAvatar("Avatar1", 150, "/images/avatar1.png");

        assertEquals("Avatar1", avatar.getName());
        assertEquals(150, avatar.getPrice());
        assertEquals("/images/avatar1.png", avatar.getPathResource());
    }

    @Test
    public void testAvatarSetters() {
        ConcreteAvatar avatar = new ConcreteAvatar("Avatar1", 150, "/images/avatar1.png");

        avatar.setName("NewAvatar");
        avatar.setPrice(200);
        avatar.setPathResource("/images/new_avatar.png");

        assertEquals("NewAvatar", avatar.getName());
        assertEquals(200, avatar.getPrice());
        assertEquals("/images/new_avatar.png", avatar.getPathResource());
    }
}
