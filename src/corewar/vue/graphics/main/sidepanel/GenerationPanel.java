package corewar.vue.graphics.main.sidepanel;

import corewar.modele.genetic.Generation;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

/**
 * Représente un bouton personnalisé pour une génération spécifique.
 * Lorsque le bouton est cliqué, une nouvelle fenêtre (GenerationFrame)
 * est ouverte, affichant les informations de cette génération.
 */
public class GenerationPanel extends JButton {

    
    /**
     * Constructeur pour le panneau de génération.
     * 
     * @param generation La génération à associer à ce panneau.
     */
    public GenerationPanel(Generation generation) {
        super("Generation " + generation.getGenerationNumber());

        // Ajouter un écouteur d'action pour ouvrir la fenêtre de génération lors du clic
        this.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new GenerationFrame(generation);
            }
        });
    }
}

