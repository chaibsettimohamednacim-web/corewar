package corewar.test.testcontrol;

import corewar.controler.control.ControlUnit;
import corewar.modele.core.instruction.AbstractInstruction;
import corewar.modele.core.instruction.Dat;
import corewar.modele.core.operand.Immediate;

import java.util.ArrayList;

public class TestControlUnit {
    public static void test() {
        
        ControlUnit controlUnit = new ControlUnit();

     
        ArrayList<AbstractInstruction> code = new ArrayList<>();
        code.add(new Dat(new Immediate(1), new Immediate(0)));  
        controlUnit.loadPrograms(code, 0);  

       
        assert controlUnit.getWarriorsNumber() == 1 : "Expected 1 warrior, got " + controlUnit.getWarriorsNumber();

        
        controlUnit.executeSimulation(5);  

        
        assert controlUnit.getWarriorsNumber() == 1 : "Expected 1 warrior after simulation, got " + controlUnit.getWarriorsNumber();

        
        controlUnit.reset();

      
        assert controlUnit.getWarriorsNumber() == 0 : "Expected 0 warriors after reset, got " + controlUnit.getWarriorsNumber();
        assert controlUnit.getRam().getSize() == 4000 : "Expected RAM size to be 4000, got " + controlUnit.getRam().getSize();
        
        System.out.println("TestControlUnit passed.");
    }

  
}

