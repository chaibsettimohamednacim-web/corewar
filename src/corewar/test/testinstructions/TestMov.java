package corewar.test.testinstructions;

import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestMov {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();


        AbstractInstruction dat = new Dat(new Immediate(0), new Immediate(0));
        ram.write(3, dat, warrior.getWarriorId());

        AbstractInstruction mov1 = new Mov(new Immediate(5), new Direct(2)); 
        ram.write(1, mov1, warrior.getWarriorId());
        mov1.execute(ram, warrior, 1);

        AbstractInstruction modified = ram.read(3, warrior.getWarriorId());
        assert modified.getBfield() == 5 : "Expected B field to be 5, got " + modified.getBfield();
        assert warrior.getNextInstruction() == 2 : "Expected next instruction to be 2, got " + warrior.getNextInstruction();


       
        AbstractInstruction dat2 = new Dat(new Immediate(4), new Immediate(7));
        ram.write(3, dat2, warrior.getWarriorId());

        AbstractInstruction mov2 = new Mov(new Direct(2), new Direct(3)); 
        ram.write(1, mov2, warrior.getWarriorId());
        mov2.execute(ram, warrior, 1);

        AbstractInstruction copied = ram.read(4, warrior.getWarriorId());
        assert copied.getAfield() == 4 && copied.getBfield() == 7 : "Expected copied A=4, B=7, got A=" + copied.getAfield() + ", B=" + copied.getBfield();

        System.out.println("TestMov passed.");
    }
}
