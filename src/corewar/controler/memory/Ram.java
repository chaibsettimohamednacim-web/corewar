package corewar.controler.memory;

import corewar.modele.core.*;
import corewar.modele.core.instruction.AbstractInstruction;
import corewar.modele.warrior.Warrior;

/**
 * Classe représentant la mémoire du simulateur MARS (Memory Array Redcode Simulator).
 * Elle gère un tableau de cellules où les instructions sont stockées et exécutées.
 */
public class Ram{
    private final Cell[] cells;
    private final int size = 4000;

    /**
     * Constructeur de la classe Ram.
     * Initialise les cellules de la mémoire.
     */
    public Ram(){
        cells = new Cell[size];
        for(int i = 0; i<size; i++){
            cells[i] = new Cell();
        }
    }

    /**
     * Retourne la taille de la mémoire.
     * 
     * @return La taille de la mémoire.
     */
    public int getSize(){
        return this.size;
    }

    /**
     * Retourne les cellules de la mémoire.
     * 
     * @return Le tableau des cellules de la mémoire.
     */
    public Cell[] getCells(){
        return cells;
    }

    /**
     * Exécute une instruction à l'adresse spécifiée dans la mémoire.
     * 
     * @param address L'adresse de la cellule à exécuter.
     * @param warrior Le guerrier qui exécute l'instruction.
     */
    public void execute(int address ,Warrior warrior){
        cells[address].updateMarker(ActionType.EXECUTE, warrior.getWarriorId());
        cells[address].getInstruction().execute(this, warrior, address);
    }

    /**
     * Écrit une instruction à l'adresse spécifiée dans la mémoire.
     * 
     * @param address L'adresse où l'instruction sera écrite.
     * @param instruction L'instruction à écrire.
     * @param warriorId L'ID du guerrier qui écrit l'instruction.
     */
    public void write(int address ,AbstractInstruction instruction,int warriorId){
        cells[address].updateMarker(ActionType.WRITE, warriorId);
        cells[address].setInstruction(instruction);
    }

    /**
     * Lit une instruction à l'adresse spécifiée dans la mémoire.
     * 
     * @param address L'adresse de la cellule à lire.
     * @param warriorId L'ID du guerrier qui lit l'instruction.
     * @return L'instruction lue à l'adresse spécifiée.
     */
    public AbstractInstruction read(int address,int warriorId){
        cells[address].updateMarker(ActionType.READ, warriorId);
        return cells[address].getInstruction();
    }

    /**
     * Retourne l'instruction stockée à l'adresse spécifiée.
     * 
     * @param address L'adresse de la cellule.
     * @return L'instruction à l'adresse donnée.
     */
    public AbstractInstruction getInstructionAt(int address){
        return cells[address].getInstruction();
    }

    /**
     * Retourne la cellule à l'adresse spécifiée.
     * 
     * @param address L'adresse de la cellule.
     * @return La cellule à l'adresse donnée.
     */
    public Cell getCellAt(int address){
        return cells[address];
    }

    /**
     * Réinitialise la mémoire en effaçant tous les marqueurs et instructions.
     */
    public void reset(){
        for(int i = 0; i<size; i++){
            cells[i].updateMarker(ActionType.NONE, -1);
            cells[i].resetInstruction();
        }
    }

    /**
     * Retourne une chaîne représentant l'état de la mémoire.
     * 
     * @return La chaîne de caractères représentant l'état des cellules de mémoire.
     */
    @Override
    public String toString(){
        String chaine="";
        for(int i=0; i<size; i++){
            chaine+= (i)+" "+cells[i]+"\n";
        }
        return chaine;
    }
}

