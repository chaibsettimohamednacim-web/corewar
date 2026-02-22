package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestJmz {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

       
        AbstractInstruction jmz = new Jmz(new Immediate(2), new Direct(1));
        ram.write(1, jmz, warrior.getWarriorId());

        
        AbstractInstruction dat = new Dat(new Immediate(0), new Immediate(0));
        ram.write(2, dat, warrior.getWarriorId());

        
        jmz.execute(ram, warrior, 1);

        
        int next = warrior.getNextInstruction();
       

        assert next == 2 : "Expected jump to address 2, but got " + next;
        System.out.println("TestJmz passed.");
    }
}
