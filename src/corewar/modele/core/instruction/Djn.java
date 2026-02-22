package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction DJN (Decrement and Jump Not Zero) dans le langage Redcode.
 * Cette instruction décrémente la valeur de l'opérande B et effectue un saut à l'adresse spécifiée
 * par l'opérande A si la valeur décrémentée n'est pas égale à zéro.
 */
public class Djn extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction DJN.
     *
     * @param operandA Le premier opérande de l'instruction, utilisé comme adresse de saut.
     * @param operandB Le deuxième opérande de l'instruction, dont la valeur sera décrémentée.
     */
    public Djn(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction DJN. Si l'opérande B est une valeur immédiate, elle est décrémentée
     * et si elle est différente de zéro, un saut est effectué à l'adresse spécifiée par l'opérande A.
     * Sinon, l'adresse de saut est recalculée en fonction de l'opérande A et l'instruction suivante est exécutée.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        int value;
        // Si l'opérande B est immédiat, décrémente sa valeur.
        if (super.getOperandB() instanceof Immediate)
            value = super.getBfield() - 1;
        else {
            // Si l'opérande B n'est pas immédiat, lire la valeur dans la RAM et la décrémenter.
            AbstractInstruction instructionB = ram.read(super.getOperandB().getAddress(ram, currentAddress),
                    warrior.getWarriorId());
            value = instructionB.getBfield() - 1;
        }

        // Si la valeur décrémentée n'est pas égale à zéro, effectuer un saut à l'adresse A.
        if (value != 0)
            warrior.addInstruction(super.getOperandA().getAddress(ram, currentAddress));
        else
            warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction DJN.
     *
     * @return Une chaîne représentant l'instruction DJN et ses opérandes.
     */
    @Override
    public String toString() {
        return "DJN " + super.getOperandA() + " , " + super.getOperandB();
    }
}

