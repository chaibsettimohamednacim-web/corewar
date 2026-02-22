package corewar.vue.graphics.main;

import corewar.controler.memory.Ram;
import corewar.modele.core.*;
import java.awt.GridLayout;
import javax.swing.JPanel;
/** une classe pour afficher la ram */
public class RamPanel extends JPanel{
    
    public RamPanel(Ram ram){

        super();
        this.setLayout( new GridLayout( 32,125   ) );
        for (Cell cell  : ram.getCells()){
            this.add(new CellPanel( cell.getMarker() ) ) ;
        }
        
        
        
    }

    
}
