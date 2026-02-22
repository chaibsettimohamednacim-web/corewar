package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction SLT (Set Less Than) dans le langage Redcode.
 * Cette instruction compare deux opérandes et saute de deux adresses si le premier opérande
 * est inférieur au second.
 */
public class Slt extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction SLT.
     *
     * @param operandA Le premier opérande à comparer.
     * @param operandB Le second opérande à comparer.
     */
    public Slt(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction SLT. Cette instruction compare l'opérande A et l'opérande B.
     * Si l'opérande A est inférieur à l'opérande B, le guerrier saute de deux adresses.
     * Sinon, il passe à l'adresse suivante.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Lire l'instruction à l'adresse de l'opérande B.
        AbstractInstruction instructionB = ram.read(super.getOperandB().getAddress(ram, currentAddress), warrior.getWarriorId());
        int valueBfield = instructionB.getBfield();
        boolean skip = false;

        // Si l'opérande A est immédiat, comparer la valeur immédiate à l'opérande B.
        if (super.getOperandA() instanceof Immediate) {
            if (super.getAfield() < valueBfield)
                skip = true;
        }
        // Sinon, comparer l'opérande A avec l'opérande B.
        else {
            AbstractInstruction instructionA = ram.read(super.getOperandA().getAddress(ram, currentAddress), warrior.getWarriorId());
            if (instructionA.getBfield() < valueBfield)
                skip = true;
        }

        // Si la condition de saut est remplie, ajouter une instruction avec un saut de deux adresses.
        if (skip)
            warrior.addInstruction((currentAddress + 2) % ram.getSize());
        // Sinon, ajouter une instruction avec un saut d'une seule adresse.
        else
            warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction SLT.
     *
     * @return Une chaîne représentant l'instruction SLT et ses opérandes.
     */
    @Override
    public String toString() {
        return "SLT " + super.getOperandA() + " , " + super.getOperandB();
    }
}

