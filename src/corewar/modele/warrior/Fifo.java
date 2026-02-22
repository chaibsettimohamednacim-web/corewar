package corewar.modele.warrior;

import corewar.modele.Ecoutable;
import corewar.vue.Ecouteur;
import java.util.LinkedList;

/**
 * Classe représentant une pile FIFO (First In, First Out) pour les instructions des guerriers.
 * Cette classe permet d'ajouter des adresses d'instructions à la pile et de retirer l'adresse de la prochaine instruction à exécuter.
 * Elle implémente l'interface Ecoutable pour notifier un écouteur lors de l'ajout ou du retrait d'instructions.
 */
public class Fifo extends LinkedList<Integer> implements Ecoutable {
    private LinkedList<Integer> execPile;
    private Ecouteur ecouteur;

    /**
     * Constructeur de la classe Fifo.
     * Initialise la pile d'exécution vide.
     */
    public Fifo() {
        execPile = new LinkedList<>();
    }

    /**
     * Ajoute une adresse à la pile d'exécution.
     * 
     * @param address L'adresse de l'instruction à ajouter à la pile.
     */
    public void addInstruction(int address) {
        execPile.add(address);
    }

    /**
     * Retire l'adresse de la prochaine instruction à exécuter de la pile.
     * 
     * @return L'adresse de la prochaine instruction à exécuter.
     */
    public int removeInstruction() {
        if(!execPile.isEmpty()){
            int nextInstruction = execPile.removeFirst();
            if (ecouteur != null) {
                ecouteur.modeleMisAJour(nextInstruction);
            }
            return nextInstruction;
        }
        else 
            return 0;
    }

    /**
     * Ajoute un écouteur pour notifier les changements dans cette pile.
     * 
     * @param e L'écouteur à ajouter.
     */
    @Override
    public void ajoutEcouteur(Ecouteur e) {
        ecouteur = e;
    }
}

