package corewar.controler.control;

import corewar.controler.memory.*;
import corewar.modele.warrior.*;
import java.util.ArrayList;
import corewar.modele.core.instruction.AbstractInstruction;

/**
 * La classe ControlUnit gère l'exécution des programmes des guerriers 
 * dans la mémoire (RAM) de Core War. Elle permet de charger les programmes, 
 * de lancer des cycles de simulation et de déterminer la fin du jeu.
 */
public class ControlUnit {
    private final Ram ram;
    private ArrayList<Warrior> warriors;
    private ArrayList<Warrior> initialWarriors;
    private int programCounter;

    /**
     * Construit une ControlUnit avec une RAM vide et aucun guerrier.
     */
    public ControlUnit() {
        this.ram = new Ram();
        this.warriors = new ArrayList<Warrior>();
        this.initialWarriors = new ArrayList<Warrior>();
        programCounter = 0;
    }

    /**
     * Retourne la liste des guerriers actuellement chargés en mémoire.
     *
     * @return la liste des guerriers actuels
     */
    public ArrayList<Warrior> getWarriors() {
        return warriors;
    }
    /**
     * Retourne la liste des guerriers chargés en mémoire avant le debut du combat.
     *
     * @return la liste des guerriers chargés en mémoire avant le debut du combat.
     */
    public ArrayList<Warrior> getInitialWarriors(){
        return initialWarriors;
    }

    /**
     * Charge un programme de guerrier dans la mémoire à une adresse donnée.
     *
     * @param code la liste des instructions du programme du guerrier
     * @param counter l'adresse de départ dans la RAM
     */
    public void loadPrograms(ArrayList<AbstractInstruction> code, int counter) {
        Warrior warrior = new Warrior();
        warrior.addInstruction(counter);
        int i = counter;
        for (AbstractInstruction instru : code) {
            ram.write(i, instru, warrior.getWarriorId());
            warrior.addExecutedInstruction(instru);
            i++;
        }
        this.warriors.add(warrior);
        this.initialWarriors.add(warrior);
    }

    /**
     * Exécute la simulation pendant un nombre maximum de cycles ou jusqu'à la fin du jeu.
     *
     * @param maxCycle le nombre maximum de cycles à exécuter
     */
    public void executeSimulation(int maxCycle) {
        int cycle = 0;
        while (!isOver() && cycle < maxCycle) {
            executeCycle();
            cycle++;
        }
    }

    /**
     * Exécute un cycle complet où chaque guerrier exécute une instruction.
     */
    public void executeCycle() {
        while (programCounter < warriors.size())
            this.execute();
        programCounter = 0;
    }

    /**
     * Exécute l'instruction suivante du guerrier courant.
     * Supprime le guerrier s'il est mort.
     */
    public void execute() {
        Warrior currentWarrior = warriors.get(programCounter);
        ram.execute(currentWarrior.getNextInstruction(), currentWarrior);

        if (currentWarrior.isDead()) {
            warriors.remove(currentWarrior);
        } else {
            programCounter++;
        }
    }

    /**
     * Réinitialise la ControlUnit en vidant la mémoire et en réinitialisant les états internes.
     */
    public void reset() {
        this.ram.reset();
        this.warriors = new ArrayList();
        this.initialWarriors =new ArrayList();
        this.programCounter = 0;
    }

    /**
     * Vérifie si la partie est terminée.
     *
     * @return true s'il reste 0 ou 1 guerrier, false sinon
     */
    public boolean isOver() {
        if (!warriors.isEmpty() && warriors.size() > 1)
            return false;
        return true;
    }

    /**
     * Retourne le nombre actuel de guerriers en jeu.
     *
     * @return le nombre de guerriers
     */
    public int getWarriorsNumber() {
        return warriors.size();
    }

    /**
     * Retourne l'instance de RAM utilisée par cette unité de contrôle.
     *
     * @return la RAM utilisée
     */
    public Ram getRam() {
        return this.ram;
    }
}

