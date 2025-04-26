package eseo.cpoo.jfx.echecpointexe.util;

import eseo.cpoo.jfx.echecpointexe.object.APiece;

/**
 * Classe factice représentant un bouton pour les tests unitaires.
 * Simule un bouton de type JavaFX pour attacher et récupérer une pièce d'échecs.
 */
public class MockButton {

    /**
     * Pièce attachée à ce faux bouton.
     */
    private APiece pieceAttached;

    /**
     * Attache une pièce à ce bouton simulé.
     *
     * @param piece La pièce à associer au bouton.
     */
    public void setPiece(APiece piece) {
        this.pieceAttached = piece;
    }

    /**
     * Récupère la pièce attachée à ce bouton.
     *
     * @return La pièce associée, ou {@code null} s'il n'y en a pas.
     */
    public APiece getPiece() {
        return pieceAttached;
    }
}
