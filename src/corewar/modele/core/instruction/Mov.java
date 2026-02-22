package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction MOV (Move) dans le langage Redcode.
 * Cette instruction copie la valeur de l'opérande A dans l'opérande B.
 * Si l'opérande A est une valeur immédiate, cette valeur est copiée dans l'opérande B.
 * Si l'opérande A est une autre instruction, cette instruction est copiée dans l'opérande B.
 */
public class Mov extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction MOV.
     *
     * @param operandA Le premier opérande, la source à copier.
     * @param operandB Le second opérande, la destination où la valeur sera copiée.
     */
    public Mov(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction MOV. L'instruction copie la valeur de l'opérande A dans l'opérande B.
     * Si l'opérande A est une valeur immédiate, elle est copiée dans l'instruction à l'adresse de l'opérande B.
     * Si l'opérande A est une instruction, celle-ci est copiée à l'adresse de l'opérande B.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Obtenir l'adresse de destination (opérande B).
        int destinationAddress = super.getOperandB().getAddress(ram, currentAddress);
        AbstractInstruction instructionToWrite;

        // Si l'opérande A est immédiat, on met la valeur immédiate dans le champ B de l'instruction de destination.
        if (super.getOperandA() instanceof Immediate) {
            instructionToWrite = ram.read(destinationAddress, warrior.getWarriorId());
            int immediateValue = super.getAfield();
            instructionToWrite.setBfield(immediateValue);
        }
        // Sinon, on copie l'instruction à l'adresse source (opérande A).
        else {
            int sourceAddress = super.getOperandA().getAddress(ram, currentAddress);
            instructionToWrite = ram.read(sourceAddress, warrior.getWarriorId()).copy();
        }

        // Écrire l'instruction dans la RAM à l'adresse de destination.
        ram.write(destinationAddress, instructionToWrite, warrior.getWarriorId());

        // Passer à l'instruction suivante.
        warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction MOV.
     *
     * @return Une chaîne représentant l'instruction MOV et ses opérandes.
     */
    @Override
    public String toString() {
        return "MOV " + super.getOperandA() + " , " + super.getOperandB();
    }
}

