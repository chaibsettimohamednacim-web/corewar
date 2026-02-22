package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestCmp {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

   
        AbstractInstruction cmp = new Cmp(new Immediate(5), new Direct(1));
        ram.write(1, cmp, warrior.getWarriorId());

       
        AbstractInstruction dat = new Dat(new Immediate(0), new Immediate(5));
        ram.write(0, dat, warrior.getWarriorId());

        cmp.execute(ram, warrior, 1);

        int next = warrior.getNextInstruction();
        
        assert next == 2 : "Expected next instruction to be 2 (because 5 == 5), got " + next;

        System.out.println("TestCmp passed.");
    }
}
