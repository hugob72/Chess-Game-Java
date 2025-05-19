package eseo.cpoo.jfx.echecpointexe.helper;

import eseo.cpoo.jfx.echecpointexe.ShopController;
import eseo.cpoo.jfx.echecpointexe.model.article.Article;
import eseo.cpoo.jfx.echecpointexe.model.article.Avatar;
import eseo.cpoo.jfx.echecpointexe.model.article.PieceDesign;
import eseo.cpoo.jfx.echecpointexe.model.article.Template;
import eseo.cpoo.jfx.echecpointexe.utils.ImageHelper;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsable de la gestion de la boutique dans l'application.
 *
 * <p>Elle gère l’affichage des articles disponibles à l’achat (avatars, modèles de pièces, thèmes de plateau)
 * dans une grille JavaFX, permet de filtrer les articles selon leur type, et stocke l’article actuellement sélectionné
 * pour achat.</p>
 *
 * <p>Les articles sont instanciés en dur lors de la construction de la classe via la méthode {@code buildArticles()}.</p>
 *
 * @see eseo.cpoo.jfx.echecpointexe.model.article.Article
 * @see eseo.cpoo.jfx.echecpointexe.ShopController
 */
public class ShopManager {

    /** Liste des articles disponibles à l’achat dans la boutique. */
    private List<Article> articles = new ArrayList<>();

    /** Article sélectionné par l’utilisateur. */
    private Article selectedArticle;

    /**
     * Constructeur de la boutique.
     * Initialise les articles disponibles via {@code buildArticles()}.
     */
    public ShopManager() {
        buildArticles();
    }

    /**
     * Initialise la liste des articles prédéfinis (avatars, modèles de pièces, templates de plateau).
     * <p>Ajoute manuellement chaque article avec ses informations de nom, prix et ressource associée.</p>
     */
    private void buildArticles() {
        articles.add(new Avatar("Avatar1", 150, "/eseo/cpoo/jfx/echecpointexe/images/icon/trophy.png"));
        articles.add(new Avatar("Avatar2", 300, "/eseo/cpoo/jfx/echecpointexe/images/icon/trophy.png"));
        articles.add(new PieceDesign("Design1", 700, "/eseo/cpoo/jfx/echecpointexe/images/pieces/setTwo"));
        articles.add(new PieceDesign("Design2", 700, "/eseo/cpoo/jfx/echecpointexe/images/pieces/setThree"));
        articles.add(new Template("Sunset Glow", 950, "orange", "deeppink"));
        articles.add(new Template("Ocean Breeze", 2000, "teal", "lightblue"));
        articles.add(new Template("Forest Calm", 850, "seagreen", "darkolivegreen"));
        articles.add(new Template("Royal Night", 1400, "midnightblue", "gold"));
        articles.add(new Template("Candy Pop", 1500, "hotpink", "aqua"));
        articles.add(new Template("Volcano Ash", 2000, "darkred", "gray"));
        articles.add(new Template("Sky Dream", 2100, "skyblue", "white"));
        articles.add(new Template("Mystic Twilight", 2300, "indigo", "plum"));
        articles.add(new Template("Neon Pulse", 20000, "lime", "magenta"));
        articles.add(new Template("Sandstorm", 1250, "burlywood", "sienna"));
    }

    /**
     * Retourne la liste des articles actuellement disponibles dans la boutique.
     *
     * @return la liste des {@link Article} disponibles
     */
    public List<Article> getArticles() {
        return articles;
    }

    /**
     * Remplace la liste actuelle des articles de la boutique.
     *
     * @param articles la nouvelle liste d’articles
     */
    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }

    /**
     * Retourne l’article actuellement sélectionné dans la boutique.
     *
     * @return l’article sélectionné, ou {@code null} si aucun
     */
    public Article getSelectedArticle() {
        return selectedArticle;
    }

    /**
     * Définit l’article actuellement sélectionné dans la boutique.
     *
     * @param selectedArticle l’article à marquer comme sélectionné
     */
    public void setSelectedArticle(Article selectedArticle) {
        this.selectedArticle = selectedArticle;
    }

    /**
     * Génère dynamiquement une grille contenant les articles filtrés par type (classe).
     * Chaque article est affiché avec une image (ou des couleurs), son nom et son prix.
     *
     * @param shopGrid le conteneur {@link GridPane} dans lequel afficher les articles
     * @param filter le type d’article à afficher (ex. {@code Avatar.class}, {@code Template.class}, etc.)
     * @param shopController le contrôleur utilisé pour afficher une boîte de confirmation à la sélection
     */
    public void generateShopGrid(GridPane shopGrid, Class<?> filter, ShopController shopController) {
        int currentRow = 0;
        int currentColumn = 0;

        List<Article> targetedArticle =  articles.stream()
                .filter(filter::isInstance)
                .toList();

        for (Article article : targetedArticle) {

            VBox vbox = new VBox();
            vbox.setAlignment(Pos.CENTER);
            vbox.setSpacing(10);

            Button articleButton = new Button();

            if (article instanceof PieceDesign piece) {
                ImageHelper.setImageToButton(
                        new Image(ShopManager.class.getResourceAsStream(piece.getPathResource() + "/Chess_rook_white.png")),
                        articleButton
                );
            } else if (article instanceof Avatar avatar) {
                ImageHelper.setImageToButton(
                        new Image(ShopManager.class.getResourceAsStream(avatar.getPathResource())),
                        articleButton
                );
            } else if (article instanceof Template template) {
                Region leftColor = new Region();
                leftColor.setPrefSize(20, 20);
                leftColor.setStyle("-fx-background-color: " + template.getFirstColor());

                Region rightColor = new Region();
                rightColor.setPrefSize(20, 20);
                rightColor.setStyle("-fx-background-color: " + template.getSecondColor());

                HBox colorBox = new HBox(leftColor, rightColor);
                colorBox.setSpacing(2);
                colorBox.setAlignment(Pos.CENTER);

                articleButton.setGraphic(colorBox);
                articleButton.setStyle("-fx-background-color: rgba(255,255,255,0.3);");
            }

            articleButton.setOnAction(event -> {
                selectedArticle = article;
                shopController.showConfirmBox(article.getName());
            });

            Text name = new Text(article.getName());
            name.setStyle("-fx-fill: white;");

            Text price = new Text(article.getPrice() + " pièces");
            price.setStyle("-fx-fill: white;");

            vbox.getChildren().addAll(articleButton, name, price);
            shopGrid.add(vbox, currentColumn, currentRow);

            currentColumn++;
            if (currentColumn == 4) {
                currentRow++;
                currentColumn = 0;
            }
        }
    }
}
