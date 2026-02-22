package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction CMP dans le langage Redcode.
 * Cette instruction compare les opérandes A et B, et modifie l'adresse de la prochaine instruction à exécuter
 * en fonction du résultat de la comparaison.
 */
public class Cmp extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction CMP.
     *
     * @param operandA Le premier opérande de l'instruction.
     * @param operandB Le deuxième opérande de l'instruction.
     */
    public Cmp(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction CMP sur la RAM, en comparant les valeurs des opérandes A et B.
     * En fonction du résultat de la comparaison, modifie l'adresse de la prochaine instruction.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Lit les instructions à l'adresse des opérandes A et B.
        AbstractInstruction instructionA = ram.read(super.getOperandA().getAddress(ram, currentAddress), warrior.getWarriorId());
        AbstractInstruction instructionB = ram.read(super.getOperandB().getAddress(ram, currentAddress), warrior.getWarriorId());

        // Compare les opérandes. Si égaux, avance de 2 instructions, sinon de 1.
        if ((super.getOperandA() instanceof Immediate && super.getAfield() == instructionB.getBfield()) || 
            (!(super.getOperandA() instanceof Immediate) && instructionA.equals(instructionB))) {
            warrior.addInstruction((currentAddress + 2) % ram.getSize());
        } else {
            warrior.addInstruction((currentAddress + 1) % ram.getSize());
        }
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction CMP.
     *
     * @return Une chaîne représentant l'instruction CMP et ses opérandes.
     */
    @Override
    public String toString() {
        return "CMP " + super.getOperandA() + " , " + super.getOperandB();
    }
}

