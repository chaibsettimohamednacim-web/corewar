package corewar.test.testinstructions;

import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestSlt {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

      
        Dat datForSlt = new Dat(new Immediate(0), new Immediate(5));
        ram.write(109, datForSlt, warrior.getWarriorId());
        
      
        Slt slt1 = new Slt(new Immediate(2), new Direct(10));
        ram.write(99, slt1, warrior.getWarriorId());
        
        
        slt1.execute(ram, warrior, 99);
        
       
        int nextInstruction1 = warrior.getNextInstruction();
        assert nextInstruction1 == 101 : "Expected jump to 101 in skip case, got " + nextInstruction1;

     
        Dat datForSlt2 = new Dat(new Immediate(0), new Immediate(5));
        ram.write(209, datForSlt2, warrior.getWarriorId());
        

        Slt slt2 = new Slt(new Immediate(7), new Direct(10));
        ram.write(199, slt2, warrior.getWarriorId());
        
       
        slt2.execute(ram, warrior, 199);
        
        
        int nextInstruction2 = warrior.getNextInstruction();
        assert nextInstruction2 == 200 : "Expected jump to 200 in non-skip case, got " + nextInstruction2;
        
        System.out.println("TestSlt passed.");
    }
    }

