import eseo.cpoo.jfx.echecpointexe.util.ImageHelper;
import javafx.scene.image.ImageView;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ImageHelperTest {

    @Test
    public void testCreateImageViewWithValidResource() {
        // Arrange : on utilise un chemin d'image que tu dois avoir dans tes ressources.
        String validPath = "/eseo/cpoo/jfx/echecpointexe/images/Chess_pawn_white.png";

        // Act
        ImageView imageView = ImageHelper.createImageView(validPath);

        // Assert
        assertNotNull(imageView);
        assertEquals(30, imageView.getFitWidth());
        assertEquals(30, imageView.getFitHeight());
    }

    @Test
    public void testCreateImageViewWithInvalidResource() {
        // Arrange : chemin d'image inexistant
        String invalidPath = "/images/does_not_exist.png";

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ImageHelper.createImageView(invalidPath);
        });

        assertTrue(exception.getMessage().contains("Image introuvable"));
    }
}
