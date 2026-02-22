package corewar.vue.graphics.program;

import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Panneau représentant un programme dans l'interface graphique.
 * Permet d'afficher et de modifier le code du programme, ainsi que de charger un fichier texte
 * contenant du code et de supprimer ce programme.
 */
public class ProgramPanel extends JPanel {
    
    private JTextArea codeField;  
    private JButton btnDelete; 

    /**
     * Constructeur du panneau de programme.
     * Initialise le panneau avec une zone de texte pour le code, des boutons pour ajouter un fichier,
     * générer le programme et supprimer le programme.
     */
    public ProgramPanel() {
        super();
        this.setBackground(Color.GRAY); 
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        codeField = new JTextArea(5, 20); 
        codeField.setLineWrap(true); 
        codeField.setWrapStyleWord(true); 

        JButton selectFileButton = new JButton("Charger un programme");
        btnDelete = new JButton("Delete");

        this.add(new JLabel("Nom du programme:"));
        this.add(selectFileButton);
        
        this.add(new JScrollPane(codeField)); 
        this.add(btnDelete);

        selectFileButton.addActionListener(this::actionPerformed);
        btnDelete.addActionListener(this::actionDelete);
    }

    /**
     * Récupère le code du programme sous forme de chaîne de caractères.
     * 
     * @return Le code du programme.
     */
    public String getCode(){
        return codeField.getText();
    }

    /**
     * Récupère le champ de texte contenant le code du programme.
     * 
     * @return Le champ de texte du code.
     */
    public JTextArea getCodeField(){
        return this.codeField;
    }

    /**
     * Ouvre un sélecteur de fichier permettant de choisir un fichier texte.
     * Le contenu du fichier sélectionné est lu et chargé dans le champ de texte.
     * 
     * @param e L'événement de clic sur le bouton "Ajouter un fichier texte".
     */
    public void actionPerformed(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers texte", "txt"));
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n"); 
                }
                codeField.setText(content.toString()); 
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la lecture du fichier: " + ex.getMessage(),
                                              "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Supprime ce panneau de programme du panneau principal.
     * 
     * @param e L'événement de clic sur le bouton "Delete".
     */
    public void actionDelete(ActionEvent e) {
        Container parent = this.getParent();
        if (parent != null) {
            ProgrammsPanel panelParent = (ProgrammsPanel) parent;
            panelParent.removeProgramPanel(this); 
        }
    }
}

