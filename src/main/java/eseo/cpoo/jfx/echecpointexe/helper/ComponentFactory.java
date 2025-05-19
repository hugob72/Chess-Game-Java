package eseo.cpoo.jfx.echecpointexe.helper;

import javafx.scene.control.Button;
import javafx.scene.shape.Circle;

/**
 * Fabrique de composants JavaFX pouvant être substituée pour des tests.
 */
public class ComponentFactory {
    public Button createButton() {
        return new Button();
    }

    public Circle createCircle() {
        return new Circle(17);
    }
}
