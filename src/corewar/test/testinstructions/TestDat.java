package corewar.test.testinstructions;
import corewar.controler.memory.Ram;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import corewar.modele.warrior.Warrior;

public class TestDat {
    public static void test() {
        Ram ram = new Ram();
        Warrior warrior = new Warrior();

        Dat dat = new Dat(new Immediate(0), new Direct(0));
        ram.write(5, dat, warrior.getWarriorId());

 
        dat.execute(ram, warrior, 5);

      
        assert warrior.isDead() : "Le warrior aurait dû être tué par l'instruction DAT.";

        boolean markerReset = true;
        for (var cell : ram.getCells()) {
            if (cell.getMarker().getWarriorId() == warrior.getWarriorId()) {
                markerReset = false;
                break;
            }
        }
        assert markerReset : "Les marqueurs du warrior auraient dû être réinitialisés.";
        System.out.println("TestDat passed.");
    }

   
}
