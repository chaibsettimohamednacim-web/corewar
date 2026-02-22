package corewar.test.testcontrol;
import corewar.controler.control.Interpretor;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;

import java.util.ArrayList;


public class TestInterpretor {

    public static void test() {
       String code = "test EQU -1 \n"+"START ADD #1, 2 \n"+"JMP START, @4 \n";

        try {
            ArrayList<AbstractInstruction> instructions = Interpretor.interpret(code, 0);

            assert instructions.size() == 2 : "Expected 2 instructions, got " + instructions.size();

            AbstractInstruction inst1 = instructions.get(0);
            AbstractInstruction inst2 = instructions.get(1);

            
            assert inst1 instanceof Add : "Expected Add instruction";
            assert inst1.getOperandA() instanceof Immediate : "Expected Immediate operand A";
            assert inst1.getOperandB() instanceof Direct : "Expected Direct operand B";
            assert inst1.getAfield() == 1 : "Expected A field to be 1";
            assert inst1.getBfield() == 2 : "Expected B field to be 2";

            
            assert inst2 instanceof Jmp : "Expected Jmp instruction";
            assert inst2.getOperandA() instanceof Direct : "Expected Direct operand A (default)";
            assert inst2.getOperandB() instanceof Indirect : "Expected Indirect operand B";
            assert inst2.getAfield() == -1 : "Expected A field to be -1 (because test EQU -1)";
            assert inst2.getBfield() == 4 : "Expected B field to be 4 (because @4)";

            System.out.println("TestInterpretor passed.");
        } catch (Exception e) {
            e.printStackTrace();
            assert false : "Exception during interpret: " + e.getMessage();
        }
    }
}
