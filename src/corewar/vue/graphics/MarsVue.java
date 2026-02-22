package corewar.vue.graphics;

import corewar.controler.control.Mars;
import corewar.modele.warrior.*;
import corewar.vue.graphics.main.*;
import corewar.vue.graphics.main.sidepanel.SidePanel;
import corewar.vue.graphics.main.sidepanel.WarriorInstructionPanel;
import corewar.vue.graphics.program.ProgrammsPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * Classe représentant la vue principale de l'application Corewar.
 * Elle gère l'interface utilisateur et interagit avec le contrôleur Mars pour exécuter les actions.
 */
public class MarsVue extends JFrame implements ActionListener, ChangeListener {

    private ButtonsPanel buttonsPanel;
    private ProgrammsPanel programmsPanel;
    private SidePanel sidePanel; 
    private JTabbedPane tab; 

    private Mars mars;
    
    /**
     * Constructeur de la vue principale.
     * Initialise les composants de l'interface utilisateur et configure les écouteurs d'événements.
     */
    public MarsVue() {
        super("Corewar Game");

        tab = new JTabbedPane();
        
        mars = new Mars();

        buttonsPanel = new ButtonsPanel();
        programmsPanel = new ProgrammsPanel();

        RamPanel ramPanel = new RamPanel(mars.getCu().getRam());
        sidePanel = new SidePanel();
        MainPanel mainPanel = new MainPanel(buttonsPanel, ramPanel, sidePanel);

        tab.add("Main", mainPanel);
        tab.add("Programmes", programmsPanel);
        tab.add("About", new AboutPanel());

        buttonsPanel.addActionListner(this);
        buttonsPanel.addChangeListner(this);

        this.add(tab);
        this.setSize(800, 600);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Gère les actions des boutons dans l'interface utilisateur.
     * En fonction du bouton cliqué, elle lance, met en pause, réinitialise la simulation,
     * ou démarre une simulation génétique.
     * 
     * @param e L'événement d'action.
     */
    @Override 
    public void actionPerformed(ActionEvent e){
        Object src  = e.getSource();
        
        if( src instanceof JButton  ){
            src = (JButton)src;
            if( src == buttonsPanel.getResumeButton()   ){
                mars.run();
            }
            else if( src == buttonsPanel.getPauseButton()  ){
                mars.pause();
            }
            else if( src == buttonsPanel.getStartButton()  ){

                ArrayList<String> codeList= programmsPanel.getCodes();
                try{
                    mars.startSimulation(codeList,Mars.DEFAULT); 
                    ArrayList<Warrior> warriors = mars.getCu().getWarriors();
                    for(Warrior warrior : warriors){
                        WarriorInstructionPanel panel = new WarriorInstructionPanel(mars.getCu().getRam(), warrior.getWarriorId());
                        warrior.getExecPile().ajoutEcouteur(panel);
                        sidePanel.addElement(panel);
                    }
                    this.buttonsPanel.switchState( ButtonsPanel.DEFAULT );
                     
                }
                catch(Exception error){
                    
                    sidePanel.reset();
                    mars.endSimulation();
                    System.out.println(error);
                }
                
            }
            else if( src == buttonsPanel.getResetButton()  ){
                this.buttonsPanel.switchState( ButtonsPanel.START );
                mars.endSimulation();
                sidePanel.reset();

            }
            else if( src == buttonsPanel.getGeneticButton()  ){
                ArrayList<String> codeList= programmsPanel.getCodes();
                try{
                    mars.startSimulation(codeList,Mars.GENETIC); 
                    mars.getGenerations().ajoutEcouteur(sidePanel);
                    
                }
                catch(Exception error){
                    mars.endSimulation();
                    System.out.println(error);
                }
                
                this.buttonsPanel.switchState( ButtonsPanel.GENETIC );
                
            }
        }
    }
    

    /**
     * Met à jour la vitesse d'exécution de la simulation en fonction de la valeur du contrôleur de vitesse.
     * 
     * @param e L'événement de changement de valeur du contrôleur de vitesse.
     */
    @Override
    public void stateChanged(ChangeEvent e) {
        JSpinner src = buttonsPanel.getSpeedControlor();
        double speed = (double) src.getValue();
        mars.setSpeed(speed);
    }
}

