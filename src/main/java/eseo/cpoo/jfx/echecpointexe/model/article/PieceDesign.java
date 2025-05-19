package eseo.cpoo.jfx.echecpointexe.model.article;

/**
 * Représente un design de pièces d’échecs disponible dans la boutique.
 */
public class PieceDesign extends Article {

    private String pathResource;

    /**
     * Construit un design de pièces avec un nom, un prix et un chemin d’image.
     *
     * @param name         le nom du design
     * @param price        le prix du design
     * @param pathResource le chemin vers les ressources graphiques du design
     */
    public PieceDesign(String name, int price, String pathResource) {
        super(name, price);
        this.pathResource = pathResource;
    }

    /**
     * Retourne le chemin vers les ressources du design.
     *
     * @return le chemin des ressources
     */
    public String getPathResource() {
        return pathResource;
    }

    /**
     * Modifie le chemin vers les ressources du design.
     *
     * @param pathResource le nouveau chemin des ressources
     */
    public void setPathResource(String pathResource) {
        this.pathResource = pathResource;
    }
}
