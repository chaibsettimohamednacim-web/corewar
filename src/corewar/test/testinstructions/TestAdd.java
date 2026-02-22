package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestAdd {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        AbstractInstruction add = new Add(new Immediate(3), new Direct(0));
        ram.write(1, add, warrior.getWarriorId());
        add.execute(ram, warrior, 1);
        assert add.getBfield() == 3 : "Expected B field to be 3 (0 + 3), got " + add.getBfield();
        assert warrior.getNextInstruction() == 2 : "Expected next instruction to be 1, got " + warrior.getNextInstruction();
        


        add = new Add(new Direct(1), new Direct(2));
        ram.write(1, add, warrior.getWarriorId());

        AbstractInstruction dat1 = new Dat(new Immediate(3), new Immediate(2));
        ram.write(2, dat1, warrior.getWarriorId());

        AbstractInstruction dat2 = new Dat(new Immediate(5), new Immediate(6));
        ram.write(3, dat2, warrior.getWarriorId());

        add.execute(ram, warrior, 1);
        assert dat2.getAfield() ==  8 &&  dat2.getBfield() == 8 : "Expected B field to be 8 (5 + 3) and expected B field to be 8 (6 + 2), got "+dat2.getAfield() + " and "+dat2.getBfield();
        
        
        System.out.println("TestAdd passed.");
    }
}
