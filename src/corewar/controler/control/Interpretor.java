package corewar.controler.control;

import corewar.controler.errors.*;
import corewar.modele.core.instruction.*;
import corewar.modele.core.operand.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Classe responsable de l'interprétation du code Core War en une liste d'instructions exécutables.
 * Elle prend en charge les labels, les pseudos-instructions (EQU), et gère les erreurs de parsing.
 */
public class Interpretor {

    /**
     * Calcule une adresse mémoire à partir d'une expression contenant des labels, des pseudos-labels,
     * ou des constantes numériques. Utilise aussi des opérations arithmétiques de base.
     *
     * @param matcher L'expression à évaluer
     * @param labels Les labels standards définis dans le programme
     * @param pseudoLabels Les labels définis avec EQU
     * @param lineCounter Numéro de ligne du code (pour les messages d'erreur)
     * @param lineCounterNoComments Compteur de ligne sans commentaires
     * @return L'adresse calculée
     * @throws Exception Si l'expression contient des labels inexistants
     */
    private static int calcAddress( String matcher , HashMap<String,Integer> labels ,HashMap<String,Integer> pseudoLabels, int lineCounter, int lineCounterNoComments) throws Exception{
        String expression = "";
        Matcher expressionMatcher = Pattern.compile("(\\w+|[-+*/()])").matcher(matcher);

        while (expressionMatcher.find()) {
            String tmp = expressionMatcher.group();
            if (tmp != null && !tmp.isEmpty()) {
                if (tmp.matches("[-*/+]|\\d+")) {
                    expression += tmp;
                } else if (labels.containsKey(tmp)) {
                    expression += (labels.get(tmp) - lineCounterNoComments +1 ) ;
                } else if (pseudoLabels.containsKey(tmp)) {
                    expression += pseudoLabels.get(tmp);
                } else {
                    throw new Exception("in line " + lineCounter + ": label \"" + tmp + "\" does not exist\n");
                }
            }
        }
        return MathParser.expressionParser(expression);
    }

    /**
     * Analyse le code source Core War ligne par ligne, en extrayant les instructions valides.
     * Valide également les labels et gère les pseudos-instructions EQU.
     *
     * @param code Le code source à interpréter
     * @param programCounter Position de départ en mémoire pour l'interprétation
     * @return Une liste d'instructions Core War interprétées
     * @throws Exception En cas d'erreur générique
     * @throws CodeParsingException Si des erreurs de syntaxe sont détectées dans le code
     */
    public static ArrayList<AbstractInstruction> interpret(String code, int programCounter) throws Exception,CodeParsingException{
        ArrayList<AbstractInstruction> instructions =new ArrayList();
        HashMap<String,Integer> labels = new HashMap<>();
        HashMap<String,Integer> pseudoLabels = new HashMap<>();
        String errors ="";

        Pattern leftImPattern  = Pattern.compile("^.*(MOV|ADD|SUB|CMP|SLT).*$");
        Pattern rightImPattern  = Pattern.compile("^.*(JMN|DJN|JMZ|JMP|SPL).*$");

        String[] lines = code.split("\\n");
        int lineCounter=1;
        int lineCounterNoComments = programCounter;
        Pattern instructionPattern = Pattern.compile("^(\\w+\\s+)?(\\w+)\\s+([#@<])?(-?\\w+([*+/-]\\w+)*)\\s*,\\s*([#@<])?(-?\\w+([*+/-]\\w+)*)\\s*$");

        for( String line : lines ){
            line =  line.split(";",2)[0].trim();
            Matcher instructionMatcher = instructionPattern.matcher(line);
            if ( instructionMatcher.matches() ){
                if( instructionMatcher.group(1) != null ) {
                    String label = instructionMatcher.group(1);
                    label = label.trim();
                    if(!labels.containsKey( label ))
                            labels.put(label, lineCounterNoComments);
                        else 
                            errors+="in line "+lineCounter+": label \""+label+"\" already exists\n";
                }
                lineCounterNoComments++;
            }
            lineCounter++;
        }

        Pattern pseudoInstructionPattern = Pattern.compile("^(\\w+)\\s+EQU\\s+(-?\\s*\\w+\\s*([*+/-]\\s*\\w+)*\\s*)\\s*$");
        lineCounter=1;
        lineCounterNoComments = programCounter;
        for( String line : lines ){
            line =  line.split(";",2)[0].trim();
            Matcher pseudoInstructionMatcher = pseudoInstructionPattern.matcher(line);
            if ( pseudoInstructionMatcher.matches() ) {
                String label = pseudoInstructionMatcher.group(1);
                if(!pseudoLabels.containsKey( label )){
                    try{
                        int value =calcAddress(pseudoInstructionMatcher.group(2),labels,pseudoLabels,lineCounter,1) ;
                        pseudoLabels.put(label, value);
                    }
                    catch(Exception e){
                        errors+=e.getMessage(); 
                    }
                }
                else 
                    errors+="in line "+lineCounter+": label \""+label+"\" already exists\n";
                lineCounterNoComments++;
            }
            else if ( line.matches("^(\\w+)\\s+EQU\\s+.*") )
                errors+="in line "+lineCounter+": expected labels or integers after EQU \n";
            lineCounter++;
        }

        

        lineCounter=1;
        lineCounterNoComments = 1+programCounter;
        for(String line : lines){
            line = line.split(";",2)[0].trim();
            Matcher fullMatcher = instructionPattern.matcher(line);
            if( fullMatcher.matches())
            {   
                if( leftImPattern.matcher(line).matches() && ( fullMatcher.group(5) !=null &&fullMatcher.group(5).equals("#")  ))
                    errors+= "in line "+lineCounter+": \""+fullMatcher.group(2)+"\" cannot have an Immediate '#' addressing mode in B operand\n" ;
                else if( rightImPattern.matcher(line).matches() && ( fullMatcher.group(5) !=null && fullMatcher.group(3).equals("#") ) )
                    errors+= "in line "+lineCounter+": \""+fullMatcher.group(2)+"\" cannot have an Immediate '#' addressing mode in A operand\n" ;
                else{
                    AbstractOperand operandA =null;
                    AbstractOperand operandB =null;
                    try{
                        operandA =createOperand( fullMatcher.group(3),calcAddress(fullMatcher.group(4) , labels,pseudoLabels , lineCounter ,lineCounterNoComments )) ;
                        operandB =createOperand( fullMatcher.group(6),calcAddress(fullMatcher.group(7) , labels,pseudoLabels , lineCounter ,lineCounterNoComments )) ;
                        AbstractInstruction instruction = createInstruction(  fullMatcher.group(2)  ,operandA , operandB , lineCounter  );
                        instructions.add(instruction);
                    }
                    catch(Exception e){
                        errors+= e.getMessage();
                    }
                }
                lineCounterNoComments++;
            }
            else if (!line.isEmpty() && !pseudoInstructionPattern.matcher(line).matches())
            {
                lineCounterNoComments++;
                if( ! line.matches("^(\\w+\\s*:)?\\s*(MOV|ADD|SUB|CMP|SLT|JMN|DJN|JMZ|JMP|SPL|DAT)\\s+.*\\s*") )
                    errors+="in line "+lineCounter+": invalid operation please check the manual\n" ;
                else if(! line.matches("^\\s*(\\w+\\s*:)?\\s*(MOV|ADD|SUB|CMP|SLT|JMN|DJN|JMZ|JMP|SPL|DAT)\\s+([#$@<]\\s*-?\\d+|\\w+)\\s*") )
                    errors+="in line "+lineCounter+": invalid A operand please check the manual\n" ;
                else
                    errors+="in line "+lineCounter+": invalid B operand please check the manual\n" ;
            }
            lineCounter++;
        }

        if(!errors.equals("") ) throw new CodeParsingException(errors);
        return instructions;
    }

    /**
     * Crée un opérande à partir de son symbole et d'une valeur résolue.
     *
     * @param operandString Le symbole représentant le type d'adressage
     * @param value La valeur associée à l'opérande
     * @return L'opérande instancié
     */
    private static AbstractOperand createOperand(String operandString , int value ){
        if (operandString == null)
            return new Direct(value);
        else if( operandString.equals("<")  )
            return new PreDecrement(value);
        else if( operandString.equals("#")  )
            return new Immediate(value);
        else 
            return new Indirect(value);
    }

    /**
     * Crée une instruction Core War à partir de son nom et de ses opérandes.
     *
     * @param instructionString Le nom de l'instruction
     * @param operandA Le premier opérande
     * @param operandB Le second opérande
     * @param lineCounter Numéro de ligne pour les messages d'erreur
     * @return Une instance de l'instruction correspondante
     * @throws Exception Si l'instruction est inconnue
     */
    private static AbstractInstruction createInstruction(String instructionString ,AbstractOperand operandA , AbstractOperand operandB , int lineCounter) throws Exception{
        if( instructionString.equals("MOV")  )
            return new Mov(operandA,operandB);
        else if( instructionString.equals("ADD")  )
            return new Add(operandA,operandB);
        else if( instructionString.equals("SUB")  ) 
            return new Sub(operandA,operandB);
        else if( instructionString.equals("DAT")  ) 
            return new Dat(operandA,operandB);
        else if( instructionString.equals("JMP")  ) 
            return new Jmp(operandA,operandB);
        else if( instructionString.equals("JMN")  ) 
            return new Jmn(operandA,operandB);
        else if( instructionString.equals("JMZ")  ) 
            return new Jmz(operandA,operandB);
        else if( instructionString.equals("SPL")  ) 
            return new Spl(operandA,operandB);
        else if( instructionString.equals("DJN")  ) 
            return new Djn(operandA,operandB);
        else if( instructionString.equals("CMP")  ) 
            return new Cmp(operandA,operandB);
        else 
            throw new Exception( "in line "+lineCounter+": invalid operation please check the manual\n" );
    }

}

