package eseo.cpoo.jfx.echecpointexe.object.Pieces.actions;

import eseo.cpoo.jfx.echecpointexe.object.Piece;

import java.awt.geom.Point2D;

public class CapturePieces {

    /**
     * Tente de capturer une pièce ennemie à la position cible.
     *
     * @param board Plateau de jeu
     * @param fromX Position X d'origine de l'attaquant
     * @param fromY Position Y d'origine de l'attaquant
     * @param toX   Position X de la cible
     * @param toY   Position Y de la cible
     * @return true si la capture a été effectuée, false sinon
     */
    public static boolean tryCapture(Piece[][] board, int fromX, int fromY, int toX, int toY) {
        Piece attacker = board[fromY][fromX];
        Piece target = board[toY][toX];

        if (attacker == null || target == null) {
            System.out.println("Aucune pièce à capturer ou attaquant introuvable.");
            return false;
        }

        if (attacker.getColor().equals(target.getColor())) {
            System.out.println("Impossible de capturer une pièce de son propre camp.");
            return false;
        }

        // Capture : remplacer la pièce adverse
        board[toY][toX] = attacker;
        board[fromY][fromX] = null;
        attacker.setPosition(new Point2D.Float(toX, toY));

        System.out.println("✔️ Capture réussie de la pièce " + target.getType() + " à (" + toX + ", " + toY + ")");
        return true;
    }
}
