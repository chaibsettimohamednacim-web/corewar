package corewar.test.testcore;

import corewar.modele.core.instruction.Dat;
import corewar.modele.core.instruction.AbstractInstruction;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

public class TestWarrior {
    public static void test() {
        Warrior w = new Warrior();

       
        assert w.getWarriorId() >= 0 : "ID du guerrier invalide";
        assert w.getWarriorName().startsWith("Warrior") : "Nom du guerrier invalide";

   
        int initialScore = w.getScore();
        assert initialScore == 4 : "Score initial incorrect";

       
        w.addInstruction(9); 
        int next = w.getNextInstruction(); 
        assert next == 9 : "Instruction mal retirée de la pile";
        assert w.getScore() == initialScore + 1 : "Score non incrémenté";

       
        AbstractInstruction i = new Dat(new Immediate(1), new Immediate(2));
        w.addExecutedInstruction(i);
        assert w.getInstructions().size() == 1 : "Instruction non enregistrée";

       
        assert !w.isDead() : "Le guerrier ne devrait pas être mort";
        w.kill();
        assert w.isDead() : "Le guerrier devrait être mort";

        System.out.println("TestWarrior passed.");
    }
}
