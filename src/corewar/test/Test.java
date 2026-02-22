package corewar.test;
import corewar.test.testinstructions.*;
import corewar.test.testoperands.*;
import corewar.test.testmemory.*;
import corewar.test.testgenetic.*;
import corewar.test.testcore.*;
import corewar.test.testcontrol.*;
public class Test
{
    public static void main(String[] args) throws Exception {
        System.out.println("instructions -------------//------------- ");
        TestAdd.test();
        TestSub.test();
        TestJmp.test();
        TestJmz.test();
        TestJmn.test();
        TestCmp.test();
        TestDat.test();
        TestMov.test();
        TestDjn.test();
       TestSlt.test();
        TestSpl.test();
        System.out.println("operands -------------//-------------");
        TestDirect.test();
        TestImmediate.test();
        TestIndirect.test();
        TestPreDecrement.test();
        System.out.println("-------------//-------------");
        TestMarker.test();
        TestCell.test();
        TestWarrior.test();
        TestGeneticEvolver.test();
        TestGeneration.test();
        TestGenerations.test();
        TestRam.test();
        TestControlUnit.test();
        TestMathParser.test();
        TestInterpretor.test();
        
        
        
    }
}
