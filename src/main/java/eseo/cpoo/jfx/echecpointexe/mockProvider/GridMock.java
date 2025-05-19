package eseo.cpoo.jfx.echecpointexe.mockProvider;

import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;

public class GridMock {

    public static final String MOCK_COLOR_1 = "#ffffff";
    public static final String MOCK_COLOR_2 = "#000000";

    static {
        // Initialise JavaFX Toolkit au chargement de la classe
        new JFXPanel();
    }

    public static GridPane getMockGrid() {
        GridPane grid = new GridPane();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Button mockButton = new Button();
                Circle mockCircle = new Circle();
                mockCircle.setVisible(false); // Par défaut comme dans ton test

                StackPane stack = new StackPane();
                stack.getChildren().addAll(mockButton, mockCircle);

                GridPane.setRowIndex(stack, row);
                GridPane.setColumnIndex(stack, col);

                grid.getChildren().add(stack);
            }
        }

        return grid;
    }
}
