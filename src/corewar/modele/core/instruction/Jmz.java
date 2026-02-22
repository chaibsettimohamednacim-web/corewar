package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction JMZ (Jump if Zero) dans le langage Redcode.
 * Cette instruction effectue un saut à l'adresse spécifiée par l'opérande A si le champ B de l'opérande B est égal à zéro.
 */
public class Jmz extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction JMZ.
     *
     * @param operandA Le premier opérande de l'instruction, qui spécifie l'adresse de saut si la condition est remplie.
     * @param operandB Le second opérande, dont le champ B sera comparé à zéro.
     */
    public Jmz(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction JMZ. Si le champ B de l'opérande B est égal à zéro, un saut est effectué à l'adresse spécifiée par l'opérande A.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Lire l'instruction à l'adresse spécifiée par l'opérande B.
        AbstractInstruction instructionToCompare = ram.read(super.getOperandB().getAddress(ram, currentAddress), warrior.getWarriorId());

        // Si le champ B de l'instruction est égal à zéro, effectuer un saut.
        if (instructionToCompare.getBfield() == 0)
            warrior.addInstruction(super.getOperandA().getAddress(ram, currentAddress));
        else
            warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction JMZ.
     *
     * @return Une chaîne représentant l'instruction JMZ et ses opérandes.
     */
    @Override
    public String toString() {
        return "JMZ " + super.getOperandA() + " , " + super.getOperandB();
    }
}

