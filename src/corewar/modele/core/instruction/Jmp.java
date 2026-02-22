package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction JMP (Jump) dans le langage Redcode.
 * Cette instruction effectue un saut inconditionnel à l'adresse spécifiée par l'opérande A.
 */
public class Jmp extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction JMP.
     *
     * @param operandA Le premier opérande de l'instruction, qui spécifie l'adresse de saut.
     * @param operandB Le second opérande (non utilisé dans l'instruction JMP).
     */
    public Jmp(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction JMP. L'exécution saute à l'adresse spécifiée par l'opérande A.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Effectuer un saut à l'adresse spécifiée par l'opérande A.
        warrior.addInstruction(super.getOperandA().getAddress(ram, currentAddress));
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction JMP.
     *
     * @return Une chaîne représentant l'instruction JMP et son opérande.
     */
    @Override
    public String toString() {
        return "JMP " + super.getOperandA();
    }
}

