package corewar.test.testinstructions;

import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestSpl {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        AbstractInstruction spl = new Spl(new Direct(3), new Immediate(0));
        ram.write(5, spl, warrior.getWarriorId());
        spl.execute(ram, warrior, 5);

        int first = warrior.getNextInstruction();
        int second = warrior.getNextInstruction(); 

        assert first == 6 : "Expected first instruction to be 6, got " + first;
        assert second == 8 : "Expected second instruction to be 8, got " + second;

        System.out.println("TestSpl passed.");
    }
}
