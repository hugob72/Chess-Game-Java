package eseo.cpoo.jfx.echecpointexe.model.article;

/**
 * Classe abstraite représentant un article disponible à l’achat.
 * Sert de base commune aux différents types d’articles (avatar, design, template...).
 */
public abstract class Article {
    //TODO A passer en private ?
    protected String name;
    protected int price;

    /**
     * Construit un nouvel article avec nom et prix.
     *
     * @param name  le nom de l’article
     * @param price le prix de l’article
     */
    public Article(String name, int price) {
        this.name = name;
        this.price = price;
    }

    /**
     * @return le nom de l’article
     */
    public String getName() {
        return name;
    }

    /**
     * Modifie le nom de l’article.
     *
     * @param name le nouveau nom
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return le prix de l’article
     */
    public int getPrice() {
        return price;
    }

    /**
     * Modifie le prix de l’article.
     *
     * @param price le nouveau prix
     */
    public void setPrice(int price) {
        this.price = price;
    }
}
