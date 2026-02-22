package corewar.modele.warrior;

import java.util.ArrayList;
import corewar.modele.core.instruction.*;

/**
 * Représente un guerrier dans le jeu Core War. Chaque guerrier a un identifiant unique,
 * un nom, un score, une pile d'exécution et une liste d'instructions qu'il exécute.
 */
public class Warrior {
    private int score; 
    private ArrayList<AbstractInstruction> instructions;
    private static int warriorCounter;
    private Fifo execPile;
    private int warriorId;
    private boolean isDead;
    private String warriorName;

    /**
     * Constructeur de la classe Warrior.
     * Initialise les propriétés d'un guerrier, y compris son identifiant, son nom, son score, 
     * et une nouvelle pile d'exécution.
     */
    public Warrior() {
        warriorId = warriorCounter ;
        warriorName = "Warrior " + warriorCounter;
        execPile = new Fifo();
        warriorCounter++;
        isDead = false;
        this.score = 4;
        this.instructions = new ArrayList<>();
    }

    /**
     * Retourne l'identifiant unique du guerrier.
     * 
     * @return L'identifiant du guerrier.
     */
    public int getWarriorId() {
        return this.warriorId;
    }

    /**
     * Retourne le nom du guerrier.
     * 
     * @return Le nom du guerrier.
     */
    public String getWarriorName() {
        return this.warriorName;
    }

    /**
     * Retourne la pile d'exécution du guerrier.
     * 
     * @return La pile d'exécution.
     */
    public Fifo getExecPile() {
        return execPile;
    }

    /**
     * Ajoute une adresse à la pile d'exécution du guerrier.
     * 
     * @param address L'adresse à ajouter à la pile d'exécution.
     */
    public void addInstruction(int address) {
        execPile.addInstruction(address);
    }

    /**
     * Récupère l'adresse de la prochaine instruction à exécuter du guerrier 
     * et incrémente son score.
     * 
     * @return L'adresse de la prochaine instruction.
     */
    public int getNextInstruction() {
        this.score++;
        return execPile.removeInstruction();
    }

    /**
     * Retourne le score actuel du guerrier.
     * 
     * @return Le score du guerrier.
     */
    public int getScore() {
        return score;
    }

    /**
     * Ajoute une instruction exécutée par le guerrier à sa liste d'instructions.
     * 
     * @param instruction L'instruction à ajouter à la liste des instructions exécutées.
     */
    public void addExecutedInstruction(AbstractInstruction instruction) {
        this.instructions.add(instruction.copy());
    }

    /**
     * Retourne la liste des instructions exécutées par le guerrier.
     * 
     * @return La liste des instructions exécutées.
     */
    public ArrayList<AbstractInstruction> getInstructions() {
        return instructions;
    }

    /**
     * Marque le guerrier comme mort.
     */
    public void kill() {
        isDead = true;
    }

    /**
     * Vérifie si le guerrier est mort.
     * 
     * @return True si le guerrier est mort, false sinon.
     */
    public boolean isDead() {
        return isDead;
    }
}

