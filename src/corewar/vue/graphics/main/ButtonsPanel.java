package corewar.vue.graphics.main;

import java.awt.Color;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.ChangeListener;

/**
 * Panneau des boutons de contrôle dans l'interface graphique.
 * Ce panneau contient des boutons pour contrôler l'exécution du jeu
 * et un sélecteur de vitesse pour ajuster la vitesse du jeu.
 */
public class ButtonsPanel extends JPanel {

    // Le contrôleur de vitesse du jeu.
    private JSpinner speedControler;
    
    // Les boutons de contrôle.
    private JButton resumeButton;
    private JButton pauseButton;
    private JButton startButton;
    private JButton resetButton;
    private JButton geneticButton;

    // Les états possibles pour les boutons de contrôle.
    public final static String START = "START";
    public final static String GENETIC = "GENETIC";
    public final static String DEFAULT = "DEFAULT"; 

    /**
     * Constructeur du panneau des boutons de contrôle.
     * Initialisation des composants graphiques et état initial des boutons.
     */
    public ButtonsPanel() {
        super(); 
        speedControler = new JSpinner(new SpinnerNumberModel(10.0, 0.5, 100.0, 0.5));
        resumeButton = new JButton("Resume");
        pauseButton = new JButton("Pause");
        startButton = new JButton("Start");
        resetButton = new JButton("Reset");
        geneticButton = new JButton("Genetic");
        
        startButton.setBackground(new Color(0, 204, 102));  // Vert pour le bouton Start
        resetButton.setBackground(new Color(255, 51, 51));  // Rouge pour le bouton Reset
        
        // Définir l'état initial des boutons (START).
        switchState(START);
    }

    /**
     * Récupère le bouton de pause.
     * 
     * @return Le bouton Pause.
     */
    public JButton getPauseButton() {
        return this.pauseButton;
    }

    /**
     * Récupère le bouton de reprise.
     * 
     * @return Le bouton Resume.
     */
    public JButton getResumeButton() {
        return this.resumeButton;
    }

    /**
     * Récupère le bouton de démarrage.
     * 
     * @return Le bouton Start.
     */
    public JButton getStartButton() {
        return this.startButton;
    }

    /**
     * Récupère le bouton de réinitialisation.
     * 
     * @return Le bouton Reset.
     */
    public JButton getResetButton() {
        return this.resetButton;
    }

    /**
     * Récupère le bouton génétique.
     * 
     * @return Le bouton Genetic.
     */
    public JButton getGeneticButton() {
        return this.geneticButton;
    }

    /**
     * Récupère le contrôleur de vitesse.
     * 
     * @return Le sélecteur de vitesse.
     */
    public JSpinner getSpeedControlor() {
        return speedControler;
    }

    /**
     * Change l'état des boutons en fonction de l'état donné.
     * Les boutons affichés varient selon l'état du jeu.
     * 
     * @param state L'état qui détermine les boutons à afficher (START, GENETIC, DEFAULT).
     */
    public void switchState(String state){
        this.removeAll();
        if(START.equals(state)){
            this.add(startButton);
            this.add(geneticButton);
        } else if(GENETIC.equals(state)){
            this.add(resumeButton);
            this.add(pauseButton);
            this.add(resetButton);
        } else {
            this.removeAll();
            speedControler.setValue(10.0);
            this.add(speedControler);
            this.add(resumeButton);
            this.add(pauseButton);
            this.add(resetButton);
        }
        revalidate();
        repaint();
    }

    /**
     * Ajoute un ActionListener aux boutons du panneau pour gérer les événements de clic.
     * 
     * @param l L'ActionListener à ajouter.
     */
    public void addActionListner(ActionListener l){
        this.resumeButton.addActionListener(l);
        this.pauseButton.addActionListener(l);
        this.startButton.addActionListener(l);
        this.resetButton.addActionListener(l);
        this.geneticButton.addActionListener(l);
    }

    /**
     * Ajoute un ChangeListener au contrôleur de vitesse pour gérer les changements de valeur.
     * 
     * @param e Le ChangeListener à ajouter.
     */
    public void addChangeListner(ChangeListener e){
        this.speedControler.addChangeListener(e);
    }
}

