package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestSub {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        AbstractInstruction sub = new Sub(new Immediate(3), new Direct(0));
        ram.write(1, sub, warrior.getWarriorId());
        sub.execute(ram, warrior, 1);
        assert sub.getBfield() == -3 : "Expected B field to be -3 (0 - 3), got " + sub.getBfield();
        assert warrior.getNextInstruction() == 2 : "Expected next instruction to be 1, got " + warrior.getNextInstruction();
        


        sub = new Sub(new Direct(1), new Direct(2));
        ram.write(1, sub, warrior.getWarriorId());

        AbstractInstruction dat1 = new Dat(new Immediate(3), new Immediate(2));
        ram.write(2, dat1, warrior.getWarriorId());

        AbstractInstruction dat2 = new Dat(new Immediate(5), new Immediate(6));
        ram.write(3, dat2, warrior.getWarriorId());

        sub.execute(ram, warrior, 1);
        assert dat2.getAfield() ==  2 &&  dat2.getBfield() == 4 : "Expected B field to be 2 (5 - 3) and expected B field to be 4 (6 - 2), got "+dat2.getAfield() + " and "+dat2.getBfield();
        
        
        System.out.println("Testsub passed.");
    }
}
