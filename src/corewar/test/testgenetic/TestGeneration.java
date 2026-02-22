package corewar.test.testgenetic;

import corewar.modele.genetic.Generation;
import corewar.modele.warrior.Warrior;

import java.util.ArrayList;

public class TestGeneration {
    public static void test() {
        ArrayList<Warrior> warriors = new ArrayList<>();

       
        Warrior w1 = new Warrior();
        Warrior w2 = new Warrior();
        Warrior w3 = new Warrior();

        for (int i = 0; i < 3; i++) w1.getScore(); 
        for (int i = 0; i < 1; i++) w2.getScore(); 
        for (int i = 0; i < 6; i++) w3.getScore(); 

        warriors.add(w1); 
        warriors.add(w2); 
        warriors.add(w3); 

        Generation gen = new Generation(warriors, 1);
        ArrayList<Warrior> sorted = gen.getWarriors();

        assert sorted.get(0).getScore() <= sorted.get(1).getScore();
        assert sorted.get(1).getScore() <= sorted.get(2).getScore();

        System.out.println("TestGeneration passed.");
    }
}

