package corewar.modele.core.operand;

import corewar.controler.memory.Ram;

/**
 * Classe abstraite représentant un opérande dans l'instruction.
 * Un opérande contient une valeur et fournit des méthodes pour manipuler et obtenir son adresse.
 */
public abstract class AbstractOperand {
    private int value;

    /**
     * Constructeur de la classe AbstractOperand.
     *
     * @param value La valeur de l'opérande.
     */
    public AbstractOperand(int value) {
        this.value = value;
    }

    /**
     * Retourne la valeur de l'opérande.
     *
     * @return La valeur de l'opérande.
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Définit la valeur de l'opérande.
     *
     * @param value La nouvelle valeur de l'opérande.
     */
    public void setValue(int value) {
        this.value = value;
    }

    /**
     * Calcule et retourne l'adresse de l'opérande dans la RAM.
     * L'adresse est calculée en appelant la méthode {@link #doGetAddress(Ram, int)} et en la normalisant
     * pour qu'elle soit valide dans les limites de la RAM.
     *
     * @param ram            La RAM où l'adresse doit être calculée.
     * @param currentAddress L'adresse actuelle à partir de laquelle le calcul est effectué.
     * @return L'adresse valide dans la RAM.
     */
    public int getAddress(Ram ram, int currentAddress) {
        int address = doGetAddress(ram, currentAddress) % ram.getSize();
        address = address < 0 ? ram.getSize() + address : address;
        return address;
    }

    /**
     * Méthode abstraite qui doit être implémentée par les sous-classes pour déterminer l'adresse de l'opérande.
     * Cette méthode sera utilisée dans {@link #getAddress(Ram, int)} pour calculer l'adresse réelle.
     *
     * @param ram            La RAM où l'adresse doit être calculée.
     * @param currentAddress L'adresse actuelle.
     * @return L'adresse calculée.
     */
    abstract public int doGetAddress(Ram ram, int currentAddress);

    /**
     * Crée et retourne une copie de cet opérande.
     * La copie est effectuée par appel dynamique du constructeur de la sous-classe avec la valeur actuelle de l'opérande.
     *
     * @return Une copie de l'opérande actuel.
     */
    public AbstractOperand copy() {
        try {
            // Création dynamique d'une copie de l'instance de la sous-classe
            return (AbstractOperand) getClass()
                    .getConstructor(int.class)
                    .newInstance(this.value);
        } catch (Exception e) {
            throw new RuntimeException("Error while copying instruction", e);
        }
    }

    /**
     * Vérifie l'égalité de cet opérande avec un autre objet.
     * Deux opérandes sont considérés égaux si leur valeur est identique.
     *
     * @param obj L'objet à comparer avec l'opérande actuel.
     * @return true si les opérandes sont égaux, sinon false.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AbstractOperand other = (AbstractOperand) obj;
        return value == other.value;
    }
}

