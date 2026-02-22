package corewar.vue.graphics.main;
import java.awt.Color;

public class Colors{
    public static Color getColor(int warriorId){
        switch((warriorId%10)){
            case 0 : 
                return new Color(255, 0, 0); // Bright Red
            case 1 : 
                return Color.GREEN; // Green
            case 2 : 
                return Color.YELLOW; // Yellow
            case 3 : 
                return new Color(138, 43, 226); // BlueViolet
            case 4 : 
                return Color.PINK; // Pink
            case 5 : 
                return new Color(0, 0, 255); // Blue
            case 6 : 
                return Color.ORANGE; // Orange
            case 7 : 
                return new Color(255, 165, 0); // DarkOrange
            case 8 : 
                return new Color(75, 0, 130); // Indigo
            case 9 : 
                return new Color(0, 255, 255); // Cyan
            default : 
                return Color.GRAY; // Gray
        }
    }
    
    
} 