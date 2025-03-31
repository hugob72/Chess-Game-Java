package eseo.cpoo.jfx.echecpointexe;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ChessboardApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Charge le fichier FXML
        System.out.println(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/chessboard-view.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/eseo/cpoo/jfx/echecpointexe/chessboard-view.fxml"));

        // Crée la scène avec le layout chargé
        Scene scene = new Scene(fxmlLoader.load(), 800, 500); // Largeur 800 pour le HBox

        // Titre de la fenêtre
        stage.setTitle("EchecPointExe");

        // Ajoute la scène et affiche la fenêtre
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}