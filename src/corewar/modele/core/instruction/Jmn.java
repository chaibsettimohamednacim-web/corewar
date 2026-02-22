package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction JMN (Jump if Not Zero) dans le langage Redcode.
 * Cette instruction effectue un saut à l'adresse spécifiée par l'opérande A si l'opérande B
 * n'est pas nul. Sinon, l'instruction suivante est exécutée.
 */
public class Jmn extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction JMN.
     *
     * @param operandA Le premier opérande de l'instruction, utilisé comme adresse de saut.
     * @param operandB Le deuxième opérande de l'instruction, dont la valeur est comparée.
     */
    public Jmn(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction JMN. Si l'opérande B est différent de zéro, l'exécution saute
     * à l'adresse spécifiée par l'opérande A. Sinon, l'instruction suivante est exécutée.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Lire l'instruction à l'adresse de l'opérande B.
        AbstractInstruction instructionToCompare = ram.read(super.getOperandB().getAddress(ram, currentAddress),
                warrior.getWarriorId());

        // Si la valeur de l'opérande B n'est pas zéro, effectuer un saut.
        if (instructionToCompare.getBfield() != 0)
            warrior.addInstruction(super.getOperandA().getAddress(ram, currentAddress));
        else
            warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction JMN.
     *
     * @return Une chaîne représentant l'instruction JMN et ses opérandes.
     */
    @Override
    public String toString() {
        return "JMN " + super.getOperandA() + " , " + super.getOperandB();
    }
}

