package corewar.test.testoperands;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.Immediate;

public class TestImmediate {
    public static void test() {
        Ram ram = new Ram();
        
        Immediate immediate = new Immediate(5);

        
        int currentAddress = 10;  
        int expected = 5;
        int result = immediate.doGetAddress(ram, currentAddress);
        assert result == expected : "Expected address " + expected + ", got " + result;
        
        String str = immediate.toString();
        assert str.startsWith("# ") : "Expected toString() to start with \"# \", got: " + str;
        assert str.contains("5") : "Expected toString() to contain \"5\", got: " + str;
        
        System.out.println("TestImmediate passed.");
    }
    
   
}
