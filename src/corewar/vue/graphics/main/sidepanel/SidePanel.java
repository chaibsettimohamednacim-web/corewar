package corewar.vue.graphics.main.sidepanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import corewar.modele.genetic.Generation;
import corewar.vue.Ecouteur;

/**
 * Panneau latéral qui contient une liste déroulante d'éléments.
 * Ce panneau permet d'ajouter dynamiquement des composants visuels, tels que les informations sur les générations.
 */
public class SidePanel extends JScrollPane implements Ecouteur {

    private JPanel contentPane;  

    /**
     * Constructeur du panneau latéral.
     * Il initialise le panneau de contenu et définit une disposition verticale (BoxLayout).
     * Un défilement vertical est ajouté au panneau.
     */
    public SidePanel(){
        super();
        contentPane = new JPanel();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        this.setViewportView(contentPane);
        this.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentPane.setBackground(Color.GRAY);
    }

    /**
     * Réinitialise le contenu du panneau latéral.
     * Cela supprime tous les composants ajoutés et redessine le panneau.
     */
    public void reset(){
        contentPane.removeAll();
        contentPane.revalidate();
        repaint();
    }

    /**
     * Ajoute un élément au panneau latéral.
     * Chaque composant ajouté est contenu dans un panneau avec un espacement fixe.
     * 
     * @param component Le composant à ajouter (par exemple, un bouton ou un panneau de génération).
     */
    public void addElement(JComponent component){
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(this.getWidth(), 64));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64)); 
        panel.add(component);
        contentPane.add(panel, BorderLayout.CENTER); 
        revalidate();
        repaint();
    }

    /**
     * Méthode de mise à jour appelée lorsque le modèle (les générations) est modifié.
     * Cette méthode crée un panneau pour la génération et l'ajoute au panneau latéral.
     * 
     * @param gen L'objet génération qui a été mis à jour.
     */
    @Override
    public void modeleMisAJour(Object gen) {
        Generation generation = (Generation)gen;
        GenerationPanel panel = new GenerationPanel(generation);
        this.addElement(panel);
    }
}

