package corewar.modele.genetic;

import java.util.ArrayList;

import corewar.modele.Ecoutable;
import corewar.modele.warrior.Warrior;
import corewar.vue.Ecouteur;

/**
 * Représente une collection de générations dans un processus génétique.
 * Cette classe gère l'ajout de nouvelles générations et la gestion d'un écouteur.
 */
public class Generations implements Ecoutable {
    private ArrayList<Generation> generations;
    private Ecouteur ecouteur;
    private int generationCount;

    /**
     * Constructeur de la classe Generations.
     * Initialise une nouvelle liste de générations et le compteur de générations.
     */
    public Generations() {
        generations = new ArrayList<>();
        generationCount = 0; 
    }

    /**
     * Retourne le nombre de générations présentes.
     * 
     * @return Le nombre de générations.
     */
    public int getGenerationCount() {
        return generationCount;
    }

    /**
     * Retourne la liste des générations.
     * 
     * @return La liste des générations.
     */
    public ArrayList<Generation> getGenerations() {
        return generations;
    }

    /**
     * Ajoute un écouteur pour recevoir des notifications lorsque le modèle est mis à jour.
     * 
     * @param e L'écouteur à ajouter.
     */
    public void ajoutEcouteur(Ecouteur e) {
        ecouteur = e; 
    }

    /**
     * Ajoute une nouvelle génération à la collection et met à jour l'écouteur si présent.
     * 
     * @param warriors les warriors de la génération à ajouter.
     */
    public void addNewGeneration(ArrayList<Warrior> warriors){
        Generation gen  = new Generation(warriors,generationCount);
        generationCount++ ;
        generations.add(gen);
        if(ecouteur != null)
            ecouteur.modeleMisAJour(gen);
    }
    
}

