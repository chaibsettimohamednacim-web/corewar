package corewar.vue.graphics.main;

import corewar.modele.core.*;
import corewar.vue.Ecouteur;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

/**
 * Panneau représentant une cellule de la mémoire avec son marqueur.
 * La cellule est mise à jour en fonction du changement de son marqueur.
 * La représentation graphique varie en fonction de l'action du marqueur (lire/écrire).
 */
public class CellPanel extends JPanel implements Ecouteur {
    
    // Le marqueur associé à la cellule.
    Marker marker;

    /**
     * Constructeur de la cellule avec le marqueur donné.
     * Le panneau s'abonne au marqueur pour être informé des mises à jour.
     * 
     * @param marker Le marqueur de la cellule.
     */
    public CellPanel(Marker marker) {
        super();
        this.marker = marker;
        marker.ajoutEcouteur(this);
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        repaint();
    }

    /**
     * Méthode appelée lorsque le modèle est mis à jour.
     * Dans ce cas, elle redessine la cellule pour refléter le changement.
     * 
     * @param o L'objet mis à jour, ici il est ignoré car la mise à jour se fait par le marqueur.
     */
    @Override
    public void modeleMisAJour(Object o) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            repaint();
        }); 
    }

    /**
     * Méthode qui dessine la cellule en fonction de l'état actuel du marqueur.
     * Elle modifie la couleur de fond de la cellule et dessine un point ou une croix 
     * selon l'action du marqueur (lire/écrire).
     * 
     * @param g L'objet Graphics utilisé pour dessiner sur le panneau.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Définir la couleur de fond en fonction du WarriorId associé au marqueur.
        this.setBackground(Colors.getColor(marker.getWarriorId()));
        
        // Dessiner selon le type d'action du marqueur (READ ou WRITE).
        switch (marker.getActionType()) {
            case READ: 
                drawPoint(g); 
                break;
            case WRITE: 
                drawCross(g); 
                break;
        }
    }

    /**
     * Méthode pour dessiner un point au centre de la cellule.
     * Utilisé lorsque l'action du marqueur est "READ".
     * 
     * @param g L'objet Graphics utilisé pour dessiner sur le panneau.
     */
    private void drawPoint(Graphics g) {
        g.setColor(Color.BLACK);
        int x = getWidth() / 2;
        int y = getHeight() / 2; 
        g.fillOval(x - 5, y - 5, 10, 10);
    }

    /**
     * Méthode pour dessiner une croix dans la cellule.
     * Utilisé lorsque l'action du marqueur est "WRITE".
     * 
     * @param g L'objet Graphics utilisé pour dessiner sur le panneau.
     */
    private void drawCross(Graphics g) {
        g.setColor(Color.BLACK);

        int width = getWidth();
        int height = getHeight();

        g.drawLine(0, 0, width, height); 
        g.drawLine(0, height, width, 0);
    }
}

