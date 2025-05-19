package eseo.cpoo.jfx.echecpointexe.model.article;

/**
 * Représente un thème graphique (template) pour le plateau d’échecs,
 * contenant deux couleurs alternées pour les cases.
 */
public class Template extends Article {

    private String firstColor;
    private String secondColor;

    /**
     * Construit un template avec ses deux couleurs, un nom et un prix.
     *
     * @param name        le nom du template
     * @param price       le prix du template
     * @param firstColor  la couleur des cases claires
     * @param secondColor la couleur des cases foncées
     */
    public Template(String name, int price, String firstColor, String secondColor) {
        super(name, price);
        this.firstColor = firstColor;
        this.secondColor = secondColor;
    }

    /**
     * Retourne la première couleur du template (cases claires).
     *
     * @return la couleur en format CSS (ex: "orange")
     */
    public String getFirstColor() {
        return firstColor;
    }

    /**
     * Définit la première couleur du template.
     *
     * @param firstColor la nouvelle couleur des cases claires
     */
    public void setFirstColor(String firstColor) {
        this.firstColor = firstColor;
    }

    /**
     * Retourne la seconde couleur du template (cases foncées).
     *
     * @return la couleur en format CSS (ex: "deeppink")
     */
    public String getSecondColor() {
        return secondColor;
    }

    /**
     * Définit la seconde couleur du template.
     *
     * @param secondColor la nouvelle couleur des cases foncées
     */
    public void setSecondColor(String secondColor) {
        this.secondColor = secondColor;
    }
}
