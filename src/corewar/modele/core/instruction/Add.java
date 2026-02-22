package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction ADD dans le langage Redcode.
 * Cette instruction effectue une addition entre les champs A ou B de deux instructions
 * et stocke le résultat dans une instruction cible.
 */
public class Add extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction ADD.
     *
     * @param operandA Le premier opérande de l'instruction.
     * @param operandB Le deuxième opérande de l'instruction.
     */
    public Add(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction ADD sur la RAM, en modifiant l'instruction cible
     * selon les opérandes de cette instruction.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        // Détermine l'adresse de destination de l'instruction à modifier.
        int destinationAddress = super.getOperandB().getAddress(ram, currentAddress);
        
        // Récupère l'instruction à destination de l'adresse.
        AbstractInstruction instructionToWrite = ram.read(destinationAddress, warrior.getWarriorId());

        // Si l'opérande A est immédiat, ajoute la valeur à l'instruction à la destination.
        if (super.getOperandA() instanceof Immediate) {
            instructionToWrite.setBfield(super.getAfield() + instructionToWrite.getBfield());
        } else {
            // Sinon, on lit l'instruction à l'adresse de l'opérande A et on effectue l'addition.
            AbstractInstruction instruction = ram.read(super.getOperandA().getAddress(ram, currentAddress), warrior.getWarriorId());
            instructionToWrite.setAfield(instruction.getAfield() + instructionToWrite.getAfield());
            instructionToWrite.setBfield(instruction.getBfield() + instructionToWrite.getBfield());
        }
        
        // Écrit l'instruction modifiée à la destination dans la RAM.
        ram.write(destinationAddress, instructionToWrite, warrior.getWarriorId());
        
        // Ajoute la prochaine instruction à exécuter pour le guerrier.
        warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction ADD.
     *
     * @return Une chaîne représentant l'instruction ADD et ses opérandes.
     */
    @Override
    public String toString() {
        return "ADD " + super.getOperandA() + " , " + super.getOperandB();
    }
}

