package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestJmp{
    
        public static void test() {
            Ram ram = new Ram();
            Warrior warrior = new Warrior();
    
            
            AbstractInstruction jmp = new Jmp(new Immediate(3), new Immediate(0));
            ram.write(1, jmp, warrior.getWarriorId());
    
            
            jmp.execute(ram, warrior, 1);
    
            
            int next = warrior.getNextInstruction();
            assert next == 3: "Expected to jump to address 3, got " + next;
    
            System.out.println("TestJmp passed.");
        }
    }
    