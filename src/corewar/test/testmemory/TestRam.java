package corewar.test.testmemory;

import corewar.controler.memory.Ram;
import corewar.modele.warrior.Warrior;
import corewar.modele.core.ActionType;
import corewar.modele.core.instruction.Mov;
import corewar.modele.core.instruction.Dat;
import corewar.modele.core.operand.Immediate;
import corewar.modele.core.Cell;

public class TestRam {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

       
        assert ram.getSize() == 4000 : "Taille RAM incorrecte";

        Mov instr = new Mov(new Immediate(1), new Immediate(2));
        ram.write(1, instr, warrior.getWarriorId());
        assert ram.getInstructionAt(1) instanceof Mov : "Instruction incorrectement écrite";
        assert ram.getCellAt(1).getMarker().getActionType() == ActionType.WRITE : "Marker WRITE manquant";

     
        ram.read(1, warrior.getWarriorId());
        assert ram.getCellAt(1).getMarker().getActionType() == ActionType.READ : "Marker READ manquant";

        
        ram.execute(1, warrior);
        assert ram.getCellAt(1).getMarker().getActionType() == ActionType.EXECUTE : "Marker EXECUTE manquant";

      
        Cell cell = ram.getCellAt(1);
        assert cell != null : "getCellAt retourne null";

      
        ram.reset();
        assert ram.getInstructionAt(1) instanceof Dat : "Reset: instruction pas remise à Dat";
        assert ram.getCellAt(1).getMarker().getActionType() == ActionType.NONE : "Reset: marker pas remis à NONE";

        
        String output = ram.toString();
        assert output.length() > 0 : "toString retourne chaîne vide";

        System.out.println("TestRam passed");
    }
}

