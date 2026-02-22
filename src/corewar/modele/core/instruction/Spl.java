package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction SPL (Split) dans le langage Redcode.
 * Cette instruction crée une copie du guerrier et l'envoie à l'adresse spécifiée par l'opérande A.
 */
public class Spl extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction SPL.
     *
     * @param operandA Le premier opérande, qui spécifie l'adresse où le guerrier doit être copié.
     * @param operandB Le second opérande, qui est ignoré dans cette instruction.
     */
    public Spl(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction SPL. Cette instruction ajoute deux nouvelles instructions à la liste 
     * des instructions du guerrier : la première lui permet de continuer à l'adresse suivante, 
     * la seconde crée une copie du guerrier à l'adresse spécifiée par l'opérande A.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Ajoute l'adresse suivante dans la liste des instructions du guerrier
        warrior.addInstruction((currentAddress + 1) % ram.getSize());

        // Ajoute une instruction à l'adresse spécifiée par l'opérande A
        warrior.addInstruction(super.getOperandA().getAddress(ram, currentAddress));
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction SPL.
     *
     * @return Une chaîne représentant l'instruction SPL et ses opérandes.
     */
    @Override
    public String toString() {
        return "SPL " + super.getOperandA() + " , " + super.getOperandB();
    }
}

