package eseo.cpoo.jfx.echecpointexe.utils;

import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ImageHelperTest {

    // Initialise le toolkit JavaFX pour les tests
    @BeforeAll
    public static void initToolkit() {
        new JFXPanel(); // force JavaFX init
    }

    @Test
    public void testCreateImageViewWithValidPath() {
        String validPath = "/eseo/cpoo/jfx/echecpointexe/images/icon/trophy.png";
        ImageView imageView = ImageHelper.createImageView(validPath);
        assertNotNull(imageView);
        assertEquals(30.0, imageView.getFitWidth());
        assertEquals(30.0, imageView.getFitHeight());
    }

    @Test
    public void testCreateImageViewWithInvalidPathThrows() {
        String invalidPath = "/invalid/path/to/image.png";
        assertThrows(IllegalArgumentException.class, () -> ImageHelper.createImageView(invalidPath));
    }

    @Test
    public void testSetImageToButtonSetsGraphic() {
        Button button = new Button();
        Image image = new Image(ImageHelper.class.getResourceAsStream("/eseo/cpoo/jfx/echecpointexe/images/icon/trophy.png"));
        ImageHelper.setImageToButton(image, button);

        assertNotNull(button.getGraphic());
        assertTrue(button.getGraphic() instanceof ImageView);

        ImageView graphic = (ImageView) button.getGraphic();
        assertEquals(30.0, graphic.getFitWidth());
        assertEquals(30.0, graphic.getFitHeight());
    }
}
