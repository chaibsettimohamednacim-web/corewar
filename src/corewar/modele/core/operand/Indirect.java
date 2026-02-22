package corewar.modele.core.operand;

import corewar.controler.memory.Ram;

/**
 * Représente un opérande de type Indirect, qui utilise une adresse indirecte pour accéder à la valeur
 * d'un autre emplacement mémoire. L'adresse retournée est obtenue en ajoutant un offset à l'adresse actuelle.
 * Cette classe hérite de {@link AbstractOperand} et fournit une implémentation spécifique pour obtenir l'adresse
 * indirecte en utilisant la RAM.
 */
public class Indirect extends AbstractOperand {

    /**
     * Constructeur de la classe Indirect.
     *
     * @param value La valeur de l'opérande Indirect, qui est utilisée comme offset pour l'adresse indirecte.
     */
    public Indirect(int value) {
        super(value);
    }

    /**
     * Calcule l'adresse indirecte en utilisant un offset basé sur la valeur de l'opérande et l'adresse actuelle.
     * Cette adresse est ensuite utilisée pour accéder à un autre emplacement mémoire dans la RAM.
     *
     * @param ram            La RAM utilisée pour le calcul de l'adresse.
     * @param currentAddress L'adresse actuelle.
     * @return L'adresse calculée à partir de l'offset et de l'adresse dans la RAM.
     */
    @Override
    public int doGetAddress(Ram ram, int currentAddress) {
        int offset = (currentAddress + super.getValue()) % ram.getSize();
        offset = offset < 0 ? ram.getSize() + offset : offset;
        return currentAddress + ram.getInstructionAt(offset).getBfield();
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'opérande Indirect.
     * Cette représentation est sous la forme de "@ <valeur>", indiquant qu'il s'agit d'un opérande indirect.
     *
     * @return La chaîne représentant l'opérande Indirect.
     */
    @Override
    public String toString() {
        return "@ " + super.getValue();
    }
}

