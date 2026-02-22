package corewar.test.testgenetic;

import corewar.controler.genetic.GeneticEvolver;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.Direct;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

import java.util.ArrayList;
import java.util.Random;

public class TestGeneticEvolver {
    public static void test() {
        
        ArrayList<Warrior> parents = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            Warrior w = new Warrior();
            for (int j = 0; j < 5; j++) {
                AbstractInstruction instr = new Add(new Immediate(j), new Immediate(j+1));
                w.addExecutedInstruction(instr);
            }
            for (int k = 0; k < 5; k++) {
                w.addInstruction(k);
            }
            parents.add(w);
        }

        int maxPop = 5;
        ArrayList<ArrayList<AbstractInstruction>> newGen = GeneticEvolver.crossoverAndMutate(parents, maxPop);

        assert newGen.size() == maxPop : "La génération suivante n'a pas la bonne taille";
        for (ArrayList<AbstractInstruction> child : newGen) {
            assert child.size() > 0 : "Un enfant n'a aucune instruction";
        }


        AbstractInstruction dat =new Dat( new Direct(0), new Direct(0));
        GeneticEvolver.mutate(dat , new Random(4));

        assert dat.getAfield() != 0 || dat.getBfield() != 0  : "La mutation n'a pas reussi";

        System.out.println("TestGeneticEvolver passed.");
    }
}

