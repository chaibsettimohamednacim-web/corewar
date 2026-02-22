package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestJmn {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        
        AbstractInstruction jmn = new Jmn(new Immediate(2), new Direct(1));
        ram.write(1, jmn, warrior.getWarriorId());

        AbstractInstruction dat = new Dat(new Immediate(0), new Immediate(5));
        ram.write(2, dat, warrior.getWarriorId());

        jmn.execute(ram, warrior, 1);

        int next = warrior.getNextInstruction();
        
        assert next == 2 : "Expected jump to address 2, got " + next;

        System.out.println("TestJmn passed.");
    }
}
