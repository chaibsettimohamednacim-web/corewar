package corewar.controler.control;

import java.util.Stack;

/**
 * Classe utilitaire permettant de parser et évaluer une expression arithmétique simple.
 * Gère les opérateurs +, -, *, / ainsi que les parenthèses.
 */
public class MathParser {

    /**
     * Analyse et évalue une expression arithmétique donnée sous forme de chaîne de caractères.
     * 
     * @param expression L'expression à évaluer (par ex : "3 + (2 * 4) - 5")
     * @return Le résultat entier de l'évaluation.
     */
    public static int expressionParser(String expression) {
        Stack<Integer> values = new Stack<>();
        Stack<Character> operators = new Stack<>();
        int i = 0;

        while (i < expression.length()) {
            char ch = expression.charAt(i);

            if (Character.isDigit(ch)) {
                // Gestion de nombres multi-chiffres
                StringBuilder sb = new StringBuilder();
                while (i < expression.length() && Character.isDigit(expression.charAt(i))) {
                    sb.append(expression.charAt(i++));
                }
                values.push(Integer.parseInt(sb.toString()));
            } else if (ch == '(') {
                operators.push(ch);
                i++;
            } else if (ch == ')') {
                // Évaluation de l'expression entre parenthèses
                while (operators.peek() != '(') {
                    processOperator(values, operators);
                }
                operators.pop(); // Retirer '('
                i++;
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                // Traitement des opérateurs
                while (!operators.isEmpty() && hasPrecedence(ch, operators.peek())) {
                    processOperator(values, operators);
                }
                operators.push(ch);
                i++;
            } else {
                i++; // Ignorer les espaces ou caractères non pertinents
            }
        }

        // Application des opérateurs restants
        while (!operators.isEmpty()) {
            processOperator(values, operators);
        }

        return values.pop();
    }

    /**
     * Applique un opérateur en haut de la pile aux deux dernières valeurs de la pile de valeurs.
     *
     * @param values    Pile des valeurs numériques.
     * @param operators Pile des opérateurs arithmétiques.
     */
    private static void processOperator(Stack<Integer> values, Stack<Character> operators) {
        char operator = operators.pop();

        int b = values.pop();
        int a = 0;
        if (!values.isEmpty())
            a = values.pop();

        int result = 0;
        switch (operator) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                result = a / b;
                break;
        }

        values.push(result);
    }

    /**
     * Détermine si un opérateur en cours doit être évalué avant un autre.
     *
     * @param operator1 L'opérateur actuel.
     * @param operator2 L'opérateur au sommet de la pile.
     * @return true si operator2 a la priorité sur operator1.
     */
    private static boolean hasPrecedence(char operator1, char operator2) {
        if (operator2 == '(' || operator2 == ')') {
            return false;
        }
        if ((operator1 == '*' || operator1 == '/') && (operator2 == '+' || operator2 == '-')) {
            return false;
        }
        return true;
    }
}

