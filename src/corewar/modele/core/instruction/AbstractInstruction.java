package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.warrior.Warrior;

/**
 * Classe abstraite représentant une instruction dans le langage Redcode.
 * Chaque instruction est composée de deux opérandes (A et B) et peut être exécutée sur la RAM.
 */
public abstract class AbstractInstruction {
    private final AbstractOperand operandA, operandB;

    /**
     * Constructeur de l'instruction.
     *
     * @param operandA Le premier opérande de l'instruction.
     * @param operandB Le deuxième opérande de l'instruction.
     */
    public AbstractInstruction(AbstractOperand operandA, AbstractOperand operandB) {
        this.operandA = operandA;
        this.operandB = operandB;
    }

    /**
     * Accède au premier opérande (A) de l'instruction.
     *
     * @return Le premier opérande.
     */
    public AbstractOperand getOperandA() {
        return operandA;
    }

    /**
     * Accède au deuxième opérande (B) de l'instruction.
     *
     * @return Le deuxième opérande.
     */
    public AbstractOperand getOperandB() {
        return operandB;
    }

    /**
     * Modifie la valeur du champ A de l'instruction.
     *
     * @param value La nouvelle valeur du champ A.
     */
    public void setAfield(int value) {
        operandA.setValue(value);
    }

    /**
     * Modifie la valeur du champ B de l'instruction.
     *
     * @param value La nouvelle valeur du champ B.
     */
    public void setBfield(int value) {
        operandB.setValue(value);
    }

    /**
     * Accède à la valeur du champ A de l'instruction.
     *
     * @return La valeur du champ A.
     */
    public int getAfield() {
        return operandA.getValue();
    }

    /**
     * Accède à la valeur du champ B de l'instruction.
     *
     * @return La valeur du champ B.
     */
    public int getBfield() {
        return operandB.getValue();
    }

    /**
     * Exécute l'instruction sur la RAM et un guerrier donné à une adresse spécifique.
     *
     * @param ram           La RAM sur laquelle l'instruction sera exécutée.
     * @param warrior       Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction.
     */
    public abstract void execute(Ram ram, Warrior warrior, int currentAddress);

    /**
     * Compare cette instruction à un autre objet pour vérifier leur égalité.
     *
     * @param object L'objet à comparer.
     * @return true si les instructions sont égales, false sinon.
     */
    @Override
    public boolean equals(Object object) {
        if (object instanceof AbstractInstruction) {
            AbstractInstruction instruction = (AbstractInstruction) object;
            if (instruction.getAfield() == this.getAfield() && instruction.getBfield() == this.getBfield()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Crée une copie de cette instruction avec des opérandes clonés.
     *
     * @return Une nouvelle instance de l'instruction avec des copies des opérandes.
     */
    public AbstractInstruction copy() {
        try {
            // Crée dynamiquement une copie de l'instance de la sous-classe
            return (AbstractInstruction) getClass()
                    .getConstructor(AbstractOperand.class, AbstractOperand.class)
                    .newInstance(operandA.copy(), operandB.copy());
        } catch (Exception e) {
            throw new RuntimeException("Error while copying instruction", e);
        }
    }
}

