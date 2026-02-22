package corewar.vue.graphics.program;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panneau contenant plusieurs panneaux de programme.
 * Ce panneau permet d'ajouter dynamiquement des panneaux de programme et de récupérer les codes des programmes ajoutés.
 */
public class ProgrammsPanel extends JPanel {
    
    private ArrayList<ProgramPanel> programsPanel;
    private int programCount = 2;
    private JButton btn; 
    
    /**
     * Constructeur du panneau des programmes.
     * Il initialise le panneau avec une grille de 2x5, ajoute les premiers panneaux de programme,
     * et ajoute un bouton permettant d'ajouter de nouveaux panneaux de programme.
     */
    public ProgrammsPanel() {
        super();
        super.setLayout(new GridLayout(2, 5)); // ici
        programsPanel = new ArrayList<>();

        btn = new JButton("Ajouter un programme");
        btn.addActionListener(e -> addNewProgramsPanel());

        for (int i = 0 ; i < 2 ; i++){
            ProgramPanel programPanel = new ProgramPanel();
            if(i == 1)
                programPanel.getCodeField().setText("test EQU -1 \n;comment \nSTART MOV @BOMB,10\nADD #1,test\nJMP START, @4\nBOMB DAT #0 , #4");
            else
                programPanel.getCodeField().setText(";programme utilisant toutes les instructions\nstart   MOV     #0, count \n           ADD     #1, count\n           SUB     #1, count\n           JMP     loop, #0\n           JMZ     loop, #2\n           JMN     loop, #4\n           DJN     loop, #4\n           SPL     #2, #count   \nloop    MOV     #count, #count ;\n           JMP start,0\ncount DAT     #0,#0\n          DAT     #0,#0"); 
             this.add(programPanel, i);
            programsPanel.add(programPanel);
        }
        
        // Ajout de panneaux vides dans la grille
        for (int i = 2; i < 9; i++) {
            this.add(new JPanel());
        }

        // Ajout du bouton pour ajouter de nouveaux programmes
        this.add(btn, 2);
    }

    /**
     * Récupère tous les codes des programmes ajoutés dans le panneau.
     * 
     * @return Une liste contenant les codes des programmes sous forme de chaînes de caractères.
     */
    public ArrayList<String> getCodes(){
        ArrayList<String> codes = new ArrayList<String>();
        for(ProgramPanel pPanel : programsPanel ){
            codes.add(pPanel.getCode());
        }
        return codes; 
    }

    /**
     * Ajoute un nouveau panneau de programme si le nombre de programmes est inférieur à 10.
     * Cela met à jour l'interface graphique et ajuste le nombre de programmes.
     */
    public void addNewProgramsPanel() {
        if (programCount < 10) {
         this.remove(9);
         ProgramPanel programPanel = new ProgramPanel();
         this.add(programPanel, programCount);
         this.programsPanel.add(programPanel);
         programCount++;
         this.revalidate();
         this.repaint();
       }
    }

    /**
     * Supprime un panneau de programme spécifique du panneau principal.
     * Si le nombre de programmes est supérieur à 2, un programme peut être supprimé,
     * et l'interface graphique est mise à jour.
     * 
     * @param programPanel Le panneau de programme à supprimer.
     */
    public void removeProgramPanel(ProgramPanel programPanel) {
       if(programCount > 2 ){
        this.remove(programPanel); 
        programsPanel.remove(programPanel); 

        // Si nous avons atteint la limite de 10 programmes, réaffiche le bouton d'ajout
        if (programCount == 10) 
            this.add(btn);
        else
            this.add(new Panel(), 9);
        programCount--;
        this.revalidate();
        this.repaint();
       }
    }
}

