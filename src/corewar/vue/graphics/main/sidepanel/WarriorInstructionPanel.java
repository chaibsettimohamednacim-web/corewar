package corewar.vue.graphics.main.sidepanel;


import corewar.controler.memory.Ram;
import corewar.vue.Ecouteur;
import corewar.vue.graphics.main.Colors;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Un panneau d'affichage des instructions d'un guerrier dans une cellule mémoire.
 * Ce panneau affiche l'adresse et l'instruction associée à un guerrier dans la mémoire.
 * Il met également à jour l'apparence en fonction du guerrier associé à l'adresse mémoire.
 */
public class WarriorInstructionPanel extends JTextField implements Ecouteur {

    // L'objet Ram, représentant la mémoire du jeu.
    private Ram ram;

    /**
     * Constructeur du panneau d'instruction du guerrier.
     * 
     * @param ram L'objet Ram qui contient la mémoire du jeu.
     */
    public WarriorInstructionPanel(Ram ram,int warriorId){

        super();
        this.ram = ram;
        this.setBackground(Colors.getColor(warriorId));
        
    }

    /**
     * Mise à jour du modèle. Cette méthode est appelée lorsque l'état du modèle change.
     * Elle met à jour l'affichage avec l'adresse et l'instruction associée,
     * et change la couleur de fond en fonction du guerrier associé à l'adresse.
     * 
     * @param o L'objet mis à jour, ici l'adresse mémoire de la cellule.
     */
    @Override
    public void modeleMisAJour(Object o) {
        SwingUtilities.invokeLater(() -> {
            int address = (int)o;
            this.setText(address+" "+ram.getInstructionAt(address));
            repaint(); 
        });
    }
}

