package eseo.cpoo.jfx.echecpointexe.helper;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

/**
 * Fabrique de composants JavaFX utilisés par InventoryManager.
 * Permet d’injecter des mocks pour les tests.
 */
public class InventoryComponentFactory {

    public Button createButton() {
        return new Button();
    }

    public VBox createVBox() {
        return new VBox();
    }

    public Region createRegion(String color) {
        Region region = new Region();
        region.setPrefSize(20, 20);
        region.setStyle("-fx-background-color: " + color);
        return region;
    }

    public HBox createHBox(Region left, Region right) {
        return new HBox(left, right);
    }

    public Text createText(String name) {
        return new Text(name);
    }

    public Image loadImage(String path) {
        return new Image(InventoryComponentFactory.class.getResourceAsStream(path));
    }
}
