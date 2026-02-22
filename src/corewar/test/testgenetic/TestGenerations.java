package corewar.test.testgenetic;

import corewar.modele.genetic.Generations;
import corewar.modele.warrior.Warrior;

import java.util.ArrayList;

public class TestGenerations {
    public static void test() {
        Generations generations = new Generations();

        assert generations.getGenerationCount() == 0 : "Compteur initial incorrect";

        ArrayList<Warrior> warriors = new ArrayList<>();
        warriors.add(new Warrior());

        generations.addNewGeneration(warriors);

        assert generations.getGenerationCount() == 1 : "Compteur après ajout incorrect";
        assert generations.getGenerations().get(0).getWarriors() == warriors : "Génération non ajoutée correctement";

        System.out.println("TestGenerations passed.");
    }
}

