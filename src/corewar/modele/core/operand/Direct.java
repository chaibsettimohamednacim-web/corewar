package corewar.modele.core.operand;

import corewar.controler.memory.Ram;

/**
 * Représente un opérande de type Direct, qui utilise une valeur directement pour calculer une adresse.
 * Cette classe hérite de {@link AbstractOperand} et fournit une implémentation spécifique pour calculer l'adresse
 * en fonction de la valeur de l'opérande et de l'adresse actuelle.
 */
public class Direct extends AbstractOperand {

    /**
     * Constructeur de la classe Direct.
     *
     * @param value La valeur de l'opérande Direct, qui sera utilisée pour calculer l'adresse.
     */
    public Direct(int value) {
        super(value);
    }

    /**
     * Calcule l'adresse de l'opérande Direct en utilisant l'adresse actuelle et la valeur de l'opérande.
     * L'adresse est calculée comme étant l'adresse actuelle + la valeur de l'opérande.
     *
     * @param ram            La RAM utilisée pour le calcul de l'adresse.
     * @param currentAddress L'adresse actuelle à partir de laquelle l'adresse finale est calculée.
     * @return L'adresse calculée.
     */
    @Override
    public int doGetAddress(Ram ram, int currentAddress) {
        return (currentAddress + super.getValue());
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'opérande Direct.
     * Cette représentation est simplement la valeur de l'opérande.
     *
     * @return La chaîne représentant l'opérande Direct.
     */
    @Override
    public String toString() {
        return "  " + super.getValue();
    }
}

