package corewar.modele.genetic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import corewar.modele.warrior.Warrior;

/**
 * Représente une génération de guerriers dans le cadre d'un processus génétique. 
 * Chaque génération contient une liste de guerriers et un numéro indiquant 
 * à quelle génération elle correspond.
 */
public class Generation {
    private ArrayList<Warrior> warriors;
    private int generationNumber;

    /**
     * Constructeur de la classe Generation.
     * 
     * @param warriors La liste des guerriers de cette génération.
     * @param generationNumber Le numéro de la génération.
     */
    public Generation(ArrayList<Warrior> warriors, int generationNumber) {
        this.warriors = warriors;
        this.generationNumber = generationNumber;
    }

    /**
     * Retourne la liste des guerriers de la génération, triée par score de manière decroissante.
     * 
     * @return La liste des guerriers triés par score.
     */
    public ArrayList<Warrior> getWarriors() {
        Collections.sort(warriors, new Comparator<Warrior>() {
            public int compare(Warrior w1, Warrior w2) {
                return Integer.compare(w2.getScore(), w1.getScore());
            }
        });
        return warriors;
    }

    /**
     * Retourne le numéro de cette génération.
     * 
     * @return Le numéro de la génération.
     */
    public int getGenerationNumber() {
        return generationNumber;
    }
}

