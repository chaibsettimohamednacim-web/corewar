package corewar.modele.core;

import corewar.modele.Ecoutable;
import corewar.vue.Ecouteur;

/**
 * Représente un marqueur utilisé dans le jeu Core War. 
 * Chaque cellule de la RAM possède un marqueur qui garde une trace de l'action effectuée sur cette cellule 
 * ainsi que l'identifiant du guerrier responsable de l'action.
 * Un marqueur peut également notifier un écouteur lorsque ses informations sont mises à jour.
 */
public class Marker implements Ecoutable {
    private int warriorId;
    private ActionType aT;
    private Ecouteur ecouteur;

    /**
     * Constructeur par défaut. Initialise l'action à {@link ActionType#NONE} et 
     * l'identifiant du guerrier à -1 (aucun guerrier n'a encore modifié ce marqueur).
     */
    public Marker() {
        this.aT = ActionType.NONE;
        this.warriorId = -1;
    }

    /**
     * Récupère l'identifiant du guerrier actuellement associé à ce marqueur.
     *
     * @return L'identifiant du guerrier.
     */
    public int getWarriorId() {
        return this.warriorId;
    }

    /**
     * Récupère le type d'action actuellement associé à ce marqueur.
     *
     * @return Le type d'action.
     */
    public ActionType getActionType() {
        return this.aT;
    }

    /**
     * Met à jour le marqueur avec un nouvel identifiant de guerrier et un nouveau type d'action. 
     * Si un écouteur est défini, il est notifié que le modèle a été mis à jour.
     *
     * @param aT Le type d'action à associer au marqueur.
     * @param warriorId L'identifiant du guerrier à associer au marqueur.
     */
    public void update(ActionType aT, int warriorId) {
        this.warriorId = warriorId;
        this.aT = aT;
        if (ecouteur != null) {
            ecouteur.modeleMisAJour(this);
        }
    }

    /**
     * Ajoute un écouteur qui sera notifié lors de la mise à jour du modèle.
     *
     * @param e L'écouteur à ajouter.
     */
    @Override
    public void ajoutEcouteur(Ecouteur e) {
        this.ecouteur = e;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères du marqueur.
     * La représentation comprend l'identifiant du guerrier et le type d'action associés au marqueur.
     *
     * @return La chaîne représentant ce marqueur sous la forme "warriorId actionType".
     */
    @Override
    public String toString() {
        return this.warriorId + " " + this.aT;
    }
}

