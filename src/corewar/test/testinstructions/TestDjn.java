package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;


public class TestDjn {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

       
        Djn djn = new Djn(new Immediate(10), new Immediate(2));
        ram.write(1, djn, warrior.getWarriorId());
        djn.execute(ram, warrior, 1);

        
        assert djn.getBfield() == 2 : "Expected B field to remain 2, got " + djn.getBfield();
        
        assert warrior.getNextInstruction() == 10 : "Expected jump to 10, got " + warrior.getNextInstruction();

        
        Djn djnDirect = new Djn(new Immediate(5), new Direct(4));
        ram.write(2, djnDirect, warrior.getWarriorId());
        
      
        AbstractInstruction dat1 = new Dat(new Immediate(0), new Immediate(3));
        ram.write(4, dat1, warrior.getWarriorId());
        
       
        djnDirect.execute(ram, warrior, 2);

        
        assert warrior.getNextInstruction() == 5 : "Expected jump to 5, got " + warrior.getNextInstruction();

        System.out.println("TestDjn passed.");
    }
}

