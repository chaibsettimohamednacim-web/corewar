package corewar.test.testcore;

import corewar.modele.core.Cell;
import corewar.modele.core.ActionType;
import corewar.modele.core.Marker;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;

public class TestCell {
    public static void test() {
        Cell cell = new Cell();

        assert cell.getInstruction() instanceof Dat : "Instruction par défaut incorrecte.";
        assert cell.getMarker().getWarriorId() == -1 : "Warrior ID par défaut incorrect.";
        assert cell.getMarker().getActionType() == ActionType.NONE : "ActionType par défaut incorrect.";

        
        Mov mov = new Mov(new Immediate(1), new Direct(2));
        cell.setInstruction(mov);
        assert cell.getInstruction() == mov : "setInstruction a échoué.";

       
        cell.updateMarker(ActionType.EXECUTE, 5);
        Marker marker = cell.getMarker();
        assert marker.getWarriorId() == 5 : "updateMarker warriorId incorrect.";
        assert marker.getActionType() == ActionType.EXECUTE : "updateMarker actionType incorrect.";

        
        cell.resetInstruction();
        assert cell.getInstruction() instanceof Dat : "resetInstruction a échoué.";

        
        cell.resetMarker();
        assert cell.getMarker().getWarriorId() == -1 : "resetMarker warriorId incorrect.";
        assert cell.getMarker().getActionType() == ActionType.NONE : "resetMarker actionType incorrect.";

        System.out.println("TestCell passed.");
    }
}
