package eseo.cpoo.jfx.echecpointexe.mockProvider;

import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class InventoryMock {

    static {
        // Initialise JavaFX Toolkit
        new JFXPanel();
    }

    public static GridPane getMockInventoryGrid(int rows, int cols) {
        GridPane grid = new GridPane();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                VBox vbox = new VBox();
                vbox.getChildren().add(new Button()); // ajout simple, modifiable
                StackPane cell = new StackPane(vbox);

                GridPane.setRowIndex(cell, row);
                GridPane.setColumnIndex(cell, col);

                grid.getChildren().add(cell);
            }
        }

        return grid;
    }
}
