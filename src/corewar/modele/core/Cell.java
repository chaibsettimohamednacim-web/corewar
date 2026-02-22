package corewar.modele.core;

import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;

/**
 * Représente une cellule dans la RAM du jeu Core War.
 * Une cellule contient une instruction et un marqueur. L'instruction est une opération à exécuter,
 * et le marqueur garde une trace des informations liées à cette cellule, telles que l'identité du guerrier
 * qui a modifié la cellule et l'état de l'instruction.
 */
public class Cell {

    private AbstractInstruction instruction;
    private final Marker marker;

    /**
     * Constructeur par défaut. Initialise l'instruction avec un objet {@link Dat} 
     * contenant des opérandes immédiats ayant la valeur 0. Le marqueur est également initialisé.
     */
    public Cell() {
        instruction = new Dat(new Immediate(0), new Immediate(0));
        this.marker = new Marker();
    }

    /**
     * Met à jour le marqueur avec l'action et l'identifiant du guerrier fourni.
     *
     * @param aT L'action à effectuer (par exemple, l'action d'un guerrier sur cette cellule).
     * @param warriorId L'identifiant du guerrier effectuant l'action.
     */
    public void updateMarker(ActionType aT, int warriorId) {
        this.marker.update(aT, warriorId);
    }

    /**
     * Récupère le marqueur de cette cellule.
     *
     * @return Le marqueur de la cellule.
     */
    public Marker getMarker() {
        return this.marker;
    }

    /**
     * Définit une nouvelle instruction pour cette cellule.
     *
     * @param instruction L'instruction à définir.
     */
    public void setInstruction(AbstractInstruction instruction) {
        this.instruction = instruction;
    }

    /**
     * Récupère l'instruction actuelle de la cellule.
     *
     * @return L'instruction stockée dans cette cellule.
     */
    public AbstractInstruction getInstruction() {
        return this.instruction;
    }

    /**
     * Réinitialise l'instruction de la cellule à une nouvelle instruction {@link Dat}
     * avec des opérandes immédiats ayant la valeur 0.
     */
    public void resetInstruction() {
        instruction = new Dat(new Immediate(0), new Immediate(0));
    }

    /**
     * Réinitialise le marqueur de la cellule. Le marqueur est mis à un état initial,
     * où aucune action n'a été effectuée et l'identifiant du guerrier est indéfini.
     */
    public void resetMarker() {
        marker.update(ActionType.NONE, -1);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de la cellule.
     * La représentation comprend l'instruction et le marqueur associés à la cellule.
     *
     * @return La chaîne représentant cette cellule sous la forme "instruction marker".
     */
    @Override
    public String toString() {
        return this.instruction + " " + this.marker;
    }
}

