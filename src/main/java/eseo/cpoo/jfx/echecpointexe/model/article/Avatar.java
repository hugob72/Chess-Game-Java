package eseo.cpoo.jfx.echecpointexe.model.article;

/**
 * Représente un avatar achetable dans la boutique.
 * Un avatar est un article ayant un chemin vers une image graphique.
 */
public class Avatar extends Article {

    private String pathResource;

    /**
     * Construit un nouvel avatar avec un nom, un prix et un chemin d'image.
     *
     * @param name         le nom de l’avatar
     * @param price        le prix de l’avatar
     * @param pathResource le chemin vers l’image de l’avatar (format relatif au classpath)
     */
    public Avatar(String name, int price, String pathResource) {
        super(name, price);
        this.pathResource = pathResource;
    }

    /**
     * Récupère le chemin vers la ressource de l’avatar.
     *
     * @return le chemin de l’image
     */
    public String getPathResource() {
        return pathResource;
    }

    /**
     * Modifie le chemin de la ressource de l’avatar.
     *
     * @param pathResource le nouveau chemin de l’image
     */
    public void setPathResource(String pathResource) {
        this.pathResource = pathResource;
    }
}
