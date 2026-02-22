package corewar.test.testoperands;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.Direct;

public class TestDirect {
    public static void test() {
        
        Ram ram = new Ram();
        
        Direct direct = new Direct(5);
        
        int currentAddress = 10;
        int expectedAddress = currentAddress + 5;
        int resultAddress = direct.doGetAddress(ram, currentAddress);
        assert resultAddress == expectedAddress : "Expected address " + expectedAddress + ", got " + resultAddress;
        
        
        String toStringValue = direct.toString();
        assert toStringValue.contains("5") : "Expected toString() to contain the value '5', got " + toStringValue;

        System.out.println("TestDirect passed.");
    }
    
   
}
