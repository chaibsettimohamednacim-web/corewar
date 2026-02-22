package corewar.controler.genetic;

import corewar.modele.core.instruction.*;
import java.util.ArrayList;
import java.util.Random;
import corewar.modele.warrior.*;

/**
 * Classe qui gère l'évolution génétique des guerriers.
 * Elle effectue le croisement et la mutation des guerriers pour générer de nouvelles populations.
 */
public class GeneticEvolver {

    /**
     * Recherche un parent parmi une liste de parents en fonction d'un score aléatoire.
     *
     * @param parents Liste des guerriers parents.
     * @param randScore Score aléatoire utilisé pour la sélection des parents.
     * @return Le guerrier parent sélectionné.
     */
    private static Warrior searchParents(ArrayList<Warrior> parents , int randScore){
        int scoreSum = 0; 
        for (Warrior warrior : parents) {
            scoreSum += warrior.getScore();
            if (scoreSum > randScore) {
                return warrior;
            }
        }
        return null;
    }

    /**
     * Effectue une mutation sur une instruction.
     * Change les valeurs des champs A ou B de l'instruction de manière aléatoire.
     *
     * @param instruction L'instruction à muter.
     * @param rand L'objet Random utilisé pour générer des valeurs aléatoires.
     */
    public static void mutate(AbstractInstruction instruction, Random rand) {
        if (rand.nextInt(1) == 0) {
            instruction.setAfield(instruction.getAfield() + (rand.nextBoolean() ? -1 : 1));
        } else {
            instruction.setBfield(instruction.getBfield() + (rand.nextBoolean() ? -1 : 1));
        }
    }

    /**
     * Effectue le croisement et la mutation de deux parents pour générer une nouvelle population.
     * La population est ensuite retournée après le croisement et la mutation des guerriers.
     *
     * @param parents Liste des guerriers parents à partir desquels la nouvelle génération sera créée.
     * @param maxPopulation Taille maximale de la population à générer.
     * @return Une liste de nouvelles générations d'instructions.
     */
    public static ArrayList<ArrayList<AbstractInstruction>> crossoverAndMutate(ArrayList<Warrior> parents, int maxPopulation) {
        ArrayList<ArrayList<AbstractInstruction>> nextGeneration = new ArrayList<>();
        Random rand = new Random();

        int scoreSum = 0;
        for (Warrior warrior : parents) {
            scoreSum += warrior.getScore();
        }

        while (nextGeneration.size() < maxPopulation) {
            int randScore = rand.nextInt(scoreSum);
            Warrior parent1 = searchParents(parents, randScore);
            randScore = rand.nextInt(scoreSum);
            Warrior parent2 = searchParents(parents, randScore);

            Warrior currentParent = rand.nextInt(1) == 0 ? parent1 : parent2;
            ArrayList<AbstractInstruction> childInstru = new ArrayList<>();

            int i = 0;
            while (currentParent.getInstructions().size() > i) {

                AbstractInstruction instruction = currentParent.getInstructions().get(i).copy();

                if (rand.nextInt(100) < 5) {
                    mutate(instruction, rand);
                }

                childInstru.add(instruction);

                if (rand.nextInt(100) < 25) {
                    currentParent = currentParent == parent1 ? parent2 : parent1;
                }

                i++;
            }
            nextGeneration.add(childInstru);
        }
        return nextGeneration;
    }
}

/*
somme des scores -> un chiffre entre 0 et la somme des scores 
warrior 1 -> 150
warrior 2 -> 50
warrior 3 -> 10 
somme -> 210

175 -> warrior 2
*/

