package corewar.test.testoperands;


import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.Dat;
import corewar.modele.core.operand.Immediate;
import corewar.modele.core.operand.PreDecrement;
import corewar.modele.warrior.Warrior;

public class TestPreDecrement {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

     
        PreDecrement operand = new PreDecrement(2);

        ram.write(12, new Dat(new Immediate(0), new Immediate(4)), warrior.getWarriorId());

        int address = operand.getAddress(ram, 10);

        assert address == 15 : "Expected address to be 15, got " + address;

        System.out.println("TestPreDecrement passed.");
    }
}
