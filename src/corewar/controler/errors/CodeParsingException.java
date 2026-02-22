package corewar.controler.errors;

import javax.swing.JOptionPane;

public class CodeParsingException extends Exception{
    public CodeParsingException(String error){
        super(error);
        JOptionPane.showMessageDialog(null, this, "Error", JOptionPane.ERROR_MESSAGE);

    }
    @Override
    public String toString(){
        return "Your code contains one or multiple errors :\n"+ super.getMessage();
    }
}