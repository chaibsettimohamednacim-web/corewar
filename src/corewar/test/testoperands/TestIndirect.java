package corewar.test.testoperands;

import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.Dat;
import corewar.modele.core.operand.Indirect;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

public class TestIndirect {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        Indirect indirect = new Indirect(2);

        ram.write(7, new Dat(new Immediate(0), new Immediate(3)), warrior.getWarriorId());

        int address = indirect.getAddress(ram, 5); 

        assert address == 8 : "Expected address to be 8, got " + address;

        System.out.println("TestIndirect passed.");
    }
}