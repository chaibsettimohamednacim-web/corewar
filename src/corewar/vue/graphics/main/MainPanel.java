package corewar.vue.graphics.main;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import corewar.vue.graphics.main.sidepanel.SidePanel;


/**
 * Panneau principal qui contient la disposition de l'interface utilisateur.
 * Il organise les panneaux en une vue principale avec un panneau de boutons, un panneau RAM et un panneau latéral.
 */
public class MainPanel extends JPanel {

    /**
     * Constructeur du panneau principal.
     * Il initialise la disposition du panneau en ajoutant les panneaux de boutons, RAM et latéral.
     * Utilise un JSplitPane pour diviser l'espace entre le panneau RAM et le panneau latéral.
     * 
     * @param buttonsPanel Le panneau contenant les boutons de contrôle.
     * @param ramPanel Le panneau représentant la mémoire RAM.
     * @param sidePanel Le panneau représentant les informations supplémentaires ou les contrôles latéraux.
     */
    public MainPanel(ButtonsPanel buttonsPanel, RamPanel ramPanel, SidePanel sidePanel) {

        super();
        this.setLayout(new BorderLayout());

        // Création du panneau divisé (JSplitPane) pour organiser le panneau RAM et le panneau latéral.
        JSplitPane centerPanel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        centerPanel.add(ramPanel);
        centerPanel.add(sidePanel);
        
        // Définition de la proportion de l'espace pour le panneau RAM par rapport au panneau latéral.
        centerPanel.setResizeWeight(0.4); // Définit 40% de l'espace pour le panneau RAM lors du redimensionnement.
        centerPanel.setDividerLocation(0.4); // Définition initiale de la position de la division.

        // Ajout du panneau divisé au panneau principal (centre).
        this.add(centerPanel, BorderLayout.CENTER);
        
        // Ajout du panneau de boutons en haut du panneau principal.
        this.add(buttonsPanel, BorderLayout.NORTH);
    }
}

