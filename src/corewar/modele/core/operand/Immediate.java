package corewar.modele.core.operand;

import corewar.controler.memory.Ram;

/**
 * Représente un opérande de type Immediate, qui contient une valeur immédiate utilisée directement dans l'exécution.
 * Cette classe hérite de {@link AbstractOperand} et fournit une implémentation spécifique pour obtenir l'adresse
 * de l'opérande immédiat.
 */
public class Immediate extends AbstractOperand {

    /**
     * Constructeur de la classe Immediate.
     *
     * @param value La valeur de l'opérande Immediate.
     */
    public Immediate(int value) {
        super(value);
    }

    /**
     * Calcule l'adresse de l'opérande Immediate. Dans le cas d'un opérande immédiat, l'adresse est simplement la valeur
     * de l'opérande lui-même, sans modification.
     *
     * @param ram            La RAM utilisée pour le calcul de l'adresse.
     * @param currentAddress L'adresse actuelle qui n'est pas utilisée pour les opérandes immédiats.
     * @return La valeur de l'opérande immédiat, qui est également l'adresse dans ce cas.
     */
    @Override
    public int doGetAddress(Ram ram, int currentAddress) {
        return (super.getValue());
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'opérande Immediate.
     * Cette représentation est sous la forme de "# <valeur>", indiquant qu'il s'agit d'un opérande immédiat.
     *
     * @return La chaîne représentant l'opérande Immediate.
     */
    @Override
    public String toString() {
        return "# " + super.getValue();
    }
}

