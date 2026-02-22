package corewar.test.testcore;

import corewar.modele.core.ActionType;
import corewar.modele.core.Marker;

public class TestMarker {
    public static void test() {
        Marker marker = new Marker();

      
        assert marker.getWarriorId() == -1 : "Expected warriorId to be -1, got " + marker.getWarriorId();
        assert marker.getActionType() == ActionType.NONE : "Expected action type NONE, got " + marker.getActionType();

        
        marker.update(ActionType.EXECUTE, 3);
        assert marker.getWarriorId() == 3 : "Expected warriorId to be 3, got " + marker.getWarriorId();
        assert marker.getActionType() == ActionType.EXECUTE : "Expected action type EXECUTE, got " + marker.getActionType();

        System.out.println("TestMarker passed.");
    }
}

