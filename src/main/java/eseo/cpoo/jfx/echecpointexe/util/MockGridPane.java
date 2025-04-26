package eseo.cpoo.jfx.echecpointexe.util;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe factice représentant une grille pour les tests unitaires.
 * Simule une {@code GridPane} JavaFX en associant des boutons fictifs à des coordonnées.
 */
public class MockGridPane {

    /**
     * Map contenant les boutons fictifs indexés par leur position (colonne, ligne).
     */
    private final Map<String, MockButton> buttons = new HashMap<>();

    /**
     * Ajoute un bouton fictif à une position spécifique dans la grille.
     *
     * @param col La colonne où ajouter le bouton.
     * @param row La ligne où ajouter le bouton.
     */
    public void addButton(int col, int row) {
        buttons.put(col + "," + row, new MockButton());
    }

    /**
     * Récupère le bouton fictif à une position spécifique dans la grille.
     *
     * @param col La colonne du bouton.
     * @param row La ligne du bouton.
     * @return Le {@link MockButton} à cette position, ou {@code null} s'il n'existe pas.
     */
    public MockButton getButtonAt(int col, int row) {
        return buttons.get(col + "," + row);
    }
}
