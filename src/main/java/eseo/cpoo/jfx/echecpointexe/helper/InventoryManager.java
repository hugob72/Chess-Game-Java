package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.InventoryController;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.article.Avatar;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.model.player.Player;
import eseo.cpoo.jfx.echecpointexe.utils.ImageHelper;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

/**
 * Classe utilitaire responsable de la gestion de l’inventaire du joueur.
 * Permet d’afficher dynamiquement les articles (template, avatars, design de pièces)
 * dans une grille graphique.
 */
public class InventoryManager {

    private static InventoryComponentFactory factory = new InventoryComponentFactory();

    private Template selectedTemplate;
    private PieceDesign selectedPieceDesign;
    private Avatar selectedAvatar;
    private Article preSelectedArticle;

    /**
     * Définit une fabrique personnalisée pour les composants JavaFX (utile pour les tests).
     *
     * @param f la fabrique à utiliser
     */
    public static void setComponentFactory(InventoryComponentFactory f) {
        factory = f;
    }

    /**
     * Constructeur vide.
     */
    public InventoryManager() {}

    /**
     * Génère la grille graphique de l’inventaire du joueur dans le GridPane fourni.
     *
     * @param inventoryPlayerGrid la grille à remplir
     * @param player              le joueur dont on affiche les articles
     * @param inventory           le contrôleur de l’inventaire (utilisé pour interaction UI)
     */
    public void generateInventoryGrid(GridPane inventoryPlayerGrid, Player player, InventoryController inventory) {
        int currentRow = 0;
        int currentColumn = 0;

        for (Article article : player.getArticles()) {
            VBox vbox = factory.createVBox();
            vbox.setAlignment(Pos.CENTER);
            vbox.setSpacing(10);

            Button articleButton = factory.createButton();

            if (article instanceof PieceDesign piece) {
                // ✅ Correction ici : getPathResource() au lieu de getPathRessource()
                Image image = factory.loadImage(piece.getPathResource() + "/Chess_rook_white.png");
                ImageHelper.setImageToButton(image, articleButton);
            } else if (article instanceof Avatar avatar) {
                // ✅ Correction ici aussi
                Image image = factory.loadImage(avatar.getPathResource());
                ImageHelper.setImageToButton(image, articleButton);
            } else if (article instanceof Template template) {
                Region leftColor = factory.createRegion(template.getFirstColor());
                Region rightColor = factory.createRegion(template.getSecondColor());

                HBox colorBox = factory.createHBox(leftColor, rightColor);
                colorBox.setSpacing(2);
                colorBox.setAlignment(Pos.CENTER);

                articleButton.setGraphic(colorBox);
            }

            articleButton.setOnAction(event -> {
                preSelectedArticle = article;
                inventory.showConfirmBox(article.getName());
            });

            Text name = factory.createText(article.getName());
            name.setStyle("-fx-fill: white;");

            vbox.getChildren().addAll(articleButton, name);
            inventoryPlayerGrid.add(vbox, currentColumn, currentRow);

            currentColumn++;
            if (currentColumn == 4) {
                currentRow++;
                currentColumn = 0;
            }
        }
    }

    public Template getSelectedTemplate() {
        return selectedTemplate;
    }

    public void setSelectedTemplate(Template selectedTemplate) {
        this.selectedTemplate = selectedTemplate;
    }

    public PieceDesign getSelectedPieceDesign() {
        return selectedPieceDesign;
    }

    public void setSelectedPieceDesign(PieceDesign selectedPieceDesign) {
        this.selectedPieceDesign = selectedPieceDesign;
    }

    public Avatar getSelectedAvatar() {
        return selectedAvatar;
    }

    public void setSelectedAvatar(Avatar selectedAvatar) {
        this.selectedAvatar = selectedAvatar;
    }

    public Article getPreSelectedArticle() {
        return preSelectedArticle;
    }

    public void setPreSelectedArticle(Article preSelectedArticle) {
        this.preSelectedArticle = preSelectedArticle;
    }
}
