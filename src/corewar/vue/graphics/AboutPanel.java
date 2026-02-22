package corewar.vue.graphics;

import javax.swing.*;
import java.awt.*;

public class AboutPanel extends JPanel {

    // Constructeur du panneau "À propos"
    public AboutPanel() {
        // Définir la disposition du panneau
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);  // Fond blanc pour la lisibilité

        // Titre principal
        JLabel titleLabel = new JLabel("<html><h2>Projet Core War</h2></html>");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Description du projet
        JLabel descriptionLabel = new JLabel("<html><p><strong>Présentation :</strong><br>" +
        "Core War est un jeu où des guerriers, des programmes en Redcode, se battent pour contrôler un espace mémoire virtuel.<br>" +
        "L'objectif est que le guerrier écrase l'autre en modifiant la mémoire où se trouvent ses instructions.<br><br>" +
        "Pour en savoir plus, visitez https://corewar.co.uk/standards/icws88.txt</p></html>");
descriptionLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Membres de l'équipe
        JLabel teamLabel = new JLabel("<html><p><strong>Membres de l'équipe :</strong><br>" +
                "Aris Bensadi<br>" +
                "Mohamed Nacim Chaib Setti<br>" +
                "Ayman Cherif<br>" +
                "Massinissa Siaghi</p></html>");
        teamLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Ajouter les éléments au panneau
        add(titleLabel);
        add(Box.createRigidArea(new Dimension(0, 20)));  // Espace entre les éléments
        add(descriptionLabel);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(teamLabel);
    }
}
