package corewar.controler.control;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import corewar.controler.genetic.GeneticEvolver;
import corewar.modele.core.instruction.AbstractInstruction;
import corewar.modele.genetic.Generation;
import corewar.modele.genetic.Generations;

/**
 * Classe principale représentant le système MARS (Memory Array Redcode Simulator).
 * Elle orchestre l'exécution des programmes, la simulation classique ou génétique,
 * et gère la vitesse d'exécution automatisée via un Timer.
 */
public class Mars {

    /** Mode d'exécution par défaut (simulation classique). */
    public static final String DEFAULT = "DEFAULT";

    /** Mode d'exécution génétique. */
    public static final String GENETIC = "GENETIC";

    /** Mode d'exécution courant. */
    private String currentMode;
    
    /**
     * Unité de contrôle gérant l'exécution des instructions en mémoire.
     */
    private final ControlUnit cu;

    /** Timer pour déclencher l'exécution répétée. */
    private Timer timer;

    /** Tâche planifiée exécutée à chaque cycle. */
    private TimerTask timerTask;

    /** Délai entre deux cycles d'exécution en millisecondes. */
    private int speed;

    /**
     * Historique des générations de programmes pour l'évolution génétique.
     */
    public Generations generations;

    /** Compteur de cycles utilisé en mode génétique. */
    private int cycle;

    /**
     * Constructeur par défaut de MARS.
     * Instancie l'unité de contrôle et initialise l'historique des générations.
     */
    public Mars() {
        this.cu = new ControlUnit();
        this.generations = new Generations();
    }

    /**
     * Retourne l'unité de contrôle interne.
     *
     * @return l'objet ControlUnit utilisé par MARS
     */
    public ControlUnit getCu() {
        return cu;
    }

    /**
     * Retourne l'historique des générations simulées en mode génétique.
     *
     * @return un objet Generations contenant les générations successives
     */
    public Generations getGenerations() {
        return generations;
    }

    /**
     * Définit la vitesse d'exécution automatique en cycles par seconde.
     *
     * @param speed nombre de cycles exécutés par seconde (doit être > 0)
     * @throws IllegalArgumentException si speed <= 0
     */
    public void setSpeed(double speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("La vitesse doit être strictement positive");
        }
        this.speed = (int) (100.0 / speed);
        if (timerTask != null) {
            pause();
            run();
        }
    }

    /**
     * Charge et interprète une liste de programmes en mémoire.
     *
     * @param codeList liste de chaînes Redcode à charger
     * @throws Exception en cas d'erreur d'interprétation ou de chargement
     */
    public void setProgramms(ArrayList<String> codeList) throws Exception {
        try {
            int numberOfWarriors = codeList.size();
            int step = cu.getRam().getSize() / numberOfWarriors;
            int counter = 0;
            for (String code : codeList) {
                ArrayList<AbstractInstruction> instructions = Interpretor.interpret(code, counter);
                cu.loadPrograms(instructions, counter);
                counter += step;
            }
        } catch (Exception error) {
            cu.reset();
            throw error;
        }
    }

    /**
     * Exécute un seul cycle de la simulation par défaut.
     * Met automatiquement en pause si tous les programmes sont terminés.
     */
    public void execute() {
        if (!cu.isOver()) {
            cu.executeCycle();
        } else {
            pause();
        }
    }

    /**
     * Exécute un seul cycle en mode génétique.
     * Met automatiquement en pause si tous les programmes sont terminés.
     */
    public void executeGenetic() {
        if (!cu.isOver()) {
            cu.executeCycle();
        } else {
            pause();
        }
    }

    /**
     * Met en pause l'exécution automatique de la simulation.
     */
    public void pause() {
        if (timerTask != null) {
            timer.cancel();
            timerTask = null;
            timer = null;
        }
    }

    /**
     * Démarre l'exécution automatique selon la vitesse définie.
     */
    public void run() {
        pause();
        timer = new Timer();
        timerTask = new TimerTask() {
            @Override
            public void run() {
                if (currentMode.equals(DEFAULT)) {
                    execute();
                } else {
                    geneticExecute();
                }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, this.speed);
    }

    /**
     * Démarre la simulation avec une liste de programmes et un mode donné.
     * Initialise la vitesse par défaut et réinitialise l'historique génétique.
     *
     * @param codeList liste de programmes à charger
     * @param mode      chaîne "DEFAULT" ou "GENETIC"
     * @throws Exception si un programme est invalide
     */
    public void startSimulation(ArrayList<String> codeList, String mode) throws Exception {
        currentMode = mode;
        if (currentMode.equals(DEFAULT)) {
            speed = 10;
            setProgramms(codeList);
            this.run();
        } else {
            cycle = 0;
            this.generations = new Generations();
            setProgramms(codeList);
            speed = 1;
            run();
        }
    }

    /**
     * Termine proprement la simulation en cours, réinitialise la mémoire et arrête le Timer.
     */
    public void endSimulation() {
        this.pause();
        cu.reset();
    }

    /**
     * Lance explicitement un Timer dédié pour le mode génétique.
     */
    public void geneticRun() {
        pause();
        timer = new Timer();
        timerTask = new TimerTask() {
            @Override
            public void run() {
                executeGenetic();
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, this.speed);
    }

    /**
     * Exécution d'un cycle génétique avec rechargement des guerriers via évolution.
     *
     * @return true si le cycle continue, false si un nouveau chargement est effectué
     */
    public boolean geneticExecute() {
        if (!cu.isOver() && cycle < 80000) {
            cu.executeCycle();
            return true;
        } else {
            ArrayList<ArrayList<AbstractInstruction>> instructions = GeneticEvolver.crossoverAndMutate(
                    cu.getInitialWarriors(), 100);
            int numberOfWarriors = instructions.size();
            int step = cu.getRam().getSize() / numberOfWarriors;
            int counter = 0;
            cu.reset();
            for (ArrayList<AbstractInstruction> instru : instructions) {
                cu.loadPrograms(instru, counter);
                counter += step;
            }
            generations.addNewGeneration((ArrayList) cu.getInitialWarriors());
            return false;
        }
    }
}
