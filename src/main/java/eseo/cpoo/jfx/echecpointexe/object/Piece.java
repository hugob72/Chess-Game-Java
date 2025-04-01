package eseo.cpoo.jfx.echecpointexe.object;

import javafx.scene.paint.Color;
import java.awt.geom.Point2D;
import java.util.ArrayList;

/**
 * @class Piece
 * @brief Classe abstraite représentant une pièce d'échecs.
 *
 * Contient les propriétés générales et les comportements communs à toutes les pièces.
 */
public abstract class Piece {
    private String type;                    /**< Type de la pièce (pion, tour, etc.) */
    private Color color;                    /**< Couleur de la pièce */
    private ArrayList<Integer> progress;    /**< Historique de progression (ex: pour le roque ou l'en passant) */
    private Point2D.Float position;         /**< Position actuelle de la pièce sur l'échiquier */
    private boolean playable;               /**< Si la pièce est jouable ou non */
    private String renderUrl;               /**< URL de l'image associée à la pièce */

    /**
     * @brief Constructeur de la classe Piece.
     * @param playable Définit si la pièce est jouable.
     * @param renderUrl URL de l’image associée à la pièce.
     */
    public Piece(boolean playable, String renderUrl){
        this.playable = playable;
        this.renderUrl = renderUrl;
    }

    /** @return La couleur de la pièce. */
    public Color getColor() {
        return color;
    }

    /** @return La position actuelle de la pièce. */
    public Point2D.Float getPosition(){
        return this.position;
    }

    /** @return Le type de la pièce. */
    public String getType() {
        return this.type;
    }

    /** @return Si la pièce est jouable. */
    public boolean isPlayable() {
        return playable;
    }

    /** @return L’URL de l’image de rendu de la pièce. */
    public String getRenderUrl(){
        return this.renderUrl;
    }

    /**
     * @brief Définit la couleur de la pièce.
     * @param color La nouvelle couleur.
     */
    public void setColor(Color color){
        this.color = color;
    }

    /**
     * @brief Définit la position de la pièce.
     * @param position La nouvelle position.
     */
    public void setPosition(Point2D.Float position){
        this.position = position;
    }

    /**
     * @brief Définit si la pièce est jouable.
     * @param playable Vrai si la pièce est jouable, faux sinon.
     */
    public void setPlayable(boolean playable){
        this.playable = playable;
    }

    /**
     * @brief Définit le type de la pièce.
     * @param type Le type (pion, roi, etc.)
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * @brief Définit l’URL de l’image de rendu.
     * @param renderUrl Le chemin vers l’image.
     */
    public void setRenderUrl(String renderUrl){
        this.renderUrl  = renderUrl;
    }

    /**
     * @brief Marque la pièce comme active. (À implémenter selon besoin)
     */
    public void isActive(){
        // TODO: Implement logic
    }

    /**
     * @brief Vérifie si la pièce est capturée.
     * @return Vrai si capturée, faux sinon.
     */
    public abstract boolean isCaptured();

    /**
     * @brief Vérifie si la pièce peut se déplacer.
     * @return Vrai si un déplacement est possible.
     */

    public abstract boolean canMove(Point2D.Float from, Point2D.Float to, Piece[][] board);

    public abstract boolean isMoveValid(int startX, int startY, int endX, int endY);

    /**
     * @brief Vérifie si la pièce peut capturer une autre.
     * @return Vrai si une capture est possible.
     */
    public abstract boolean canCapture();

    public void moveTo(Point2D.Float destination) {
        setPosition(destination);
        // éventuellement setPlayable(false) ou autre
    }

}
