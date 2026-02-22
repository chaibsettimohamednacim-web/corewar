package corewar.modele.core.operand;

import corewar.controler.memory.Ram;

/**
 * Représente un opérande de type PreDecrement. Cet opérande décremente l'adresse obtenue après avoir appliqué
 * un offset à l'adresse actuelle, avant de l'utiliser pour accéder à la valeur dans la RAM.
 * Cette classe hérite de {@link AbstractOperand} et fournit une implémentation spécifique pour obtenir l'adresse
 * après un pré-décrément.
 */
public class PreDecrement extends AbstractOperand {

    /**
     * Constructeur de la classe PreDecrement.
     *
     * @param value La valeur de l'opérande PreDecrement, qui est utilisée comme offset pour l'adresse.
     */
    public PreDecrement(int value) {
        super(value);
    }

    /**
     * Calcule l'adresse après un pré-décrément. L'adresse est d'abord calculée en ajoutant un offset
     * à l'adresse actuelle. Ensuite, la valeur du champ B est utilisée pour obtenir l'adresse finale,
     * après décrémentation de 1.
     *
     * @param ram            La RAM utilisée pour obtenir l'instruction à l'adresse calculée.
     * @param currentAddress L'adresse actuelle.
     * @return L'adresse calculée après décrémentation.
     */
    @Override
    public int doGetAddress(Ram ram, int currentAddress) {
        int offset = (currentAddress + super.getValue()) % ram.getSize();
        offset = offset < 0 ? ram.getSize() + offset : offset;
        return offset + ram.getInstructionAt(offset).getBfield() - 1;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'opérande PreDecrement.
     * Cette représentation est sous la forme de "< <valeur>", indiquant qu'il s'agit d'un opérande
     * de type pré-décrément.
     *
     * @return La chaîne représentant l'opérande PreDecrement.
     */
    @Override
    public String toString() {
        return "< " + super.getValue();
    }
}

