package corewar.vue.graphics.main.sidepanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

import corewar.modele.core.instruction.AbstractInstruction;
import corewar.modele.genetic.Generation;
import corewar.modele.warrior.Warrior;

/**
 * Classe représentant une fenêtre affichant les informations d'une génération
 * de guerriers, ainsi que leur code source.
 * Cette fenêtre affiche une liste de guerriers, et en cliquant sur un guerrier,
 * son programme est affiché dans un champ de texte.
 */
public class GenerationFrame extends JFrame {

    /**
     * Constructeur de la fenêtre de la génération.
     * 
     * @param gen La génération de guerriers à afficher.
     */
    public GenerationFrame(Generation gen) {

        super("Generation " + gen.getGenerationNumber());

        // Création du panneau de défilement pour les guerriers
        JScrollPane warriorsPane = new JScrollPane();
        JTextArea warriorProgram = new JTextArea();
        JPanel contentPane = new JPanel();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        warriorsPane.setViewportView(contentPane);
        warriorsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentPane.setBackground(Color.GRAY);

        // Ajouter chaque guerrier à la fenêtre
        for (Warrior warrior : gen.getWarriors()) {

            // Bouton pour chaque guerrier
            JButton warriorButton = new JButton(warrior.getWarriorName()+" score: "+ warrior.getScore());
            JPanel panel = new JPanel(new BorderLayout());
            panel.setPreferredSize(new Dimension(contentPane.getWidth(), 20));
            panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
            panel.add(warriorButton);

            // Action lors du clic sur un guerrier
            warriorButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String code = "";
                    for (AbstractInstruction instru : warrior.getInstructions()) {
                        code += instru + "\n";
                    }
                    warriorProgram.setText(code);
                }
            });

            contentPane.add(panel, BorderLayout.CENTER);
        }
        warriorsPane.setViewportView(contentPane);

        // Définir la disposition de la fenêtre principale
        this.setLayout(new BorderLayout());

        // Panneau central avec scission horizontale
        JSplitPane centerPanel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        centerPanel.setLeftComponent(warriorsPane);
        centerPanel.setRightComponent(new JScrollPane(warriorProgram));
        centerPanel.setResizeWeight(0.7); // 70% pour warriorsPane lors du redimensionnement
        centerPanel.setDividerLocation(0.3); // Position initiale du séparateur

        // Ajouter le panneau central à la fenêtre
        this.add(centerPanel, BorderLayout.CENTER);

        // Paramètres de la fenêtre
        this.setSize(600, 400);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}

