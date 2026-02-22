package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.Cell;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction DAT dans le langage Redcode.
 * Cette instruction est utilisée pour tuer le guerrier qui l'exécute et réinitialiser
 * les marqueurs de la RAM associés à ce guerrier.
 */
public class Dat extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction DAT.
     *
     * @param operandA Le premier opérande de l'instruction.
     * @param operandB Le deuxième opérande de l'instruction.
     */
    public Dat(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction DAT. Le guerrier qui l'exécute est tué, et tous les marqueurs
     * associés à ce guerrier dans la RAM sont réinitialisés.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Tue le guerrier et réinitialise les marqueurs associés.
        warrior.kill();
        for (Cell cell : ram.getCells()) {
            if (cell.getMarker().getWarriorId() == warrior.getWarriorId()) {
                cell.resetMarker();
            }
        }
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction DAT.
     *
     * @return Une chaîne représentant l'instruction DAT et ses opérandes.
     */
    @Override
    public String toString() {
        return "DAT " + super.getOperandA() + " , " + super.getOperandB();
    }
}

