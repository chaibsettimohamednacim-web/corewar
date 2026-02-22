package corewar.modele.core.instruction;

import corewar.controler.memory.Ram;
import corewar.modele.core.operand.AbstractOperand;
import corewar.modele.core.operand.Immediate;
import corewar.modele.warrior.Warrior;

/**
 * Représente l'instruction SUB (Soustraction) dans le langage Redcode.
 * Cette instruction effectue une soustraction sur les champs A et B de l'instruction 
 * située à l'adresse donnée par l'opérande B.
 */
public class Sub extends AbstractInstruction {

    /**
     * Constructeur pour l'instruction SUB.
     *
     * @param operandA Le premier opérande, qui spécifie la valeur à soustraire.
     * @param operandB Le second opérande, qui spécifie l'adresse où la soustraction doit être effectuée.
     */
    public Sub(AbstractOperand operandA, AbstractOperand operandB) {
        super(operandA, operandB);
    }

    /**
     * Exécute l'instruction SUB. Cette instruction soustrait les valeurs des champs A et B de 
     * l'instruction située à l'adresse spécifiée par l'opérande B, en fonction de l'opérande A.
     * Si l'opérande A est immédiat, la soustraction est effectuée directement avec la valeur de l'immédiat.
     * Sinon, la soustraction est effectuée entre les champs A et B des instructions source et destination.
     *
     * @param ram            La RAM dans laquelle l'instruction sera exécutée.
     * @param warrior        Le guerrier qui exécute l'instruction.
     * @param currentAddress L'adresse mémoire actuelle de l'instruction à exécuter.
     */
    @Override
    public void execute(Ram ram, Warrior warrior, int currentAddress) {
        int destinationAddress = super.getOperandB().getAddress(ram, currentAddress);
        AbstractInstruction instructionToWrite = ram.read(destinationAddress, warrior.getWarriorId());

        if (super.getOperandA() instanceof Immediate) {
            // Soustraction avec la valeur immédiate de l'opérande A
            instructionToWrite.setBfield(instructionToWrite.getBfield() - super.getAfield());
        } else {
            // Soustraction avec les valeurs des instructions
            AbstractInstruction instruction = ram.read(super.getOperandA().getAddress(ram, currentAddress), warrior.getWarriorId());
            instructionToWrite.setAfield(instructionToWrite.getAfield() - instruction.getAfield());
            instructionToWrite.setBfield(instructionToWrite.getBfield() - instruction.getBfield());
        }

        // Écriture du résultat dans la RAM
        ram.write(destinationAddress, instructionToWrite, warrior.getWarriorId());

        // Ajout de l'instruction suivante dans la liste des instructions du guerrier
        warrior.addInstruction((currentAddress + 1) % ram.getSize());
    }

    /**
     * Retourne une représentation sous forme de chaîne de l'instruction SUB.
     *
     * @return Une chaîne représentant l'instruction SUB et ses opérandes.
     */
    @Override
    public String toString() {
        return "SUB " + super.getOperandA() + " , " + super.getOperandB();
    }
}

